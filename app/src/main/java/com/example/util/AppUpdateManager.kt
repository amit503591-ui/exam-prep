package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

data class AppReleaseInfo(
    val tagName: String,
    val versionName: String,
    val releaseNotes: String,
    val apkDownloadUrl: String,
    val htmlUrl: String,
    val assetSizeBytes: Long,
    val isUpdateAvailable: Boolean
)

sealed interface UpdateCheckResult {
    data class Success(val info: AppReleaseInfo) : UpdateCheckResult
    data class Error(val message: String) : UpdateCheckResult
}

object AppUpdateManager {

    private val repoSlugRegex = Regex("""^[A-Za-z0-9._-]+/[A-Za-z0-9._-]+$""")

    fun sanitizeRepoSlug(raw: String): String {
        val cleaned = raw.trim()
            .removePrefix("https://github.com/")
            .removePrefix("http://github.com/")
            .removePrefix("github.com/")
            .trimEnd('/')
            .removeSuffix(".git")
        return cleaned
    }

    fun isValidRepoSlug(raw: String): Boolean = repoSlugRegex.matches(sanitizeRepoSlug(raw))

    suspend fun checkGitHubRelease(repoSlug: String): UpdateCheckResult = withContext(Dispatchers.IO) {
        val cleanSlug = sanitizeRepoSlug(repoSlug)
        if (!repoSlugRegex.matches(cleanSlug)) {
            return@withContext UpdateCheckResult.Error(
                "Enter a valid GitHub repository like amit503591-ui/exam-prep"
            )
        }
        val apiUrl = "https://api.github.com/repos/$cleanSlug/releases/latest"
        var conn: HttpURLConnection? = null
        try {
            conn = (URL(apiUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 10_000
                readTimeout = 10_000
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("User-Agent", "DailyPulse-Android/${BuildConfig.VERSION_NAME}")
            }
            val code = conn.responseCode
            if (code == 404) {
                return@withContext UpdateCheckResult.Error("No published GitHub release found for $cleanSlug yet.")
            }
            if (code !in 200..299) {
                return@withContext UpdateCheckResult.Error("GitHub API returned HTTP $code")
            }
            val body = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val json = JSONObject(body)
            val tagName = json.optString("tag_name").trim()
            val remoteVer = tagName.removePrefix("v").removePrefix("V").trim()
            val notes = json.optString("body").trim().ifBlank { "Bug fixes and content improvements." }
            val htmlUrl = json.optString("html_url").trim()

            var apkUrl = ""
            var apkSize = 0L
            val assets = json.optJSONArray("assets")
            if (assets != null) {
                for (i in 0 until assets.length()) {
                    val asset = assets.getJSONObject(i)
                    val name = asset.optString("name")
                    if (name.endsWith(".apk", ignoreCase = true)) {
                        val candidateUrl = asset.optString("browser_download_url")
                        if (candidateUrl.startsWith("https://")) {
                            apkUrl = candidateUrl
                            apkSize = asset.optLong("size", 0L)
                            break
                        }
                    }
                }
            }

            val newer = isRemoteVersionNewer(remoteVer, BuildConfig.VERSION_NAME)
            UpdateCheckResult.Success(
                AppReleaseInfo(
                    tagName = tagName.ifBlank { "v$remoteVer" },
                    versionName = remoteVer,
                    releaseNotes = notes,
                    apkDownloadUrl = apkUrl,
                    htmlUrl = htmlUrl,
                    assetSizeBytes = apkSize,
                    isUpdateAvailable = newer
                )
            )
        } catch (e: Exception) {
            UpdateCheckResult.Error("Update check failed: ${e.localizedMessage ?: "network unavailable"}")
        } finally {
            conn?.disconnect()
        }
    }

    /**
     * Compares semantic versions and optional CI build suffixes so tags like
     * "v2.2.0.5" or "v2.2.0-b5" are reliably detected as newer than "2.2.0".
     */
    fun isRemoteVersionNewer(remote: String, local: String): Boolean {
        val (rCore, rBuild) = splitVersionAndBuild(remote)
        val (lCore, lBuild) = splitVersionAndBuild(local)
        val maxLen = maxOf(rCore.size, lCore.size)
        for (i in 0 until maxLen) {
            val rv = rCore.getOrElse(i) { 0 }
            val lv = lCore.getOrElse(i) { 0 }
            if (rv != lv) return rv > lv
        }
        return rBuild > lBuild
    }

    private fun splitVersionAndBuild(raw: String): Pair<List<Int>, Int> {
        val clean = raw.trim().removePrefix("v").removePrefix("V")
        val dashIdx = clean.indexOf('-')
        val coreStr = if (dashIdx >= 0) clean.substring(0, dashIdx) else clean
        val buildNum = if (dashIdx >= 0) {
            clean.substring(dashIdx + 1).filter(Char::isDigit).toIntOrNull() ?: 0
        } else {
            0
        }
        val parts = coreStr.split(".").map { it.takeWhile(Char::isDigit).toIntOrNull() ?: 0 }
        return parts to buildNum
    }

    suspend fun downloadApk(
        context: Context,
        downloadUrl: String,
        onProgress: (Int) -> Unit
    ): Result<File> = withContext(Dispatchers.IO) {
        if (!downloadUrl.startsWith("https://")) {
            return@withContext Result.failure(IllegalArgumentException("Only HTTPS APK downloads are allowed."))
        }
        val targetDir = File(context.cacheDir, "digests").apply { mkdirs() }
        val targetFile = File(targetDir, "dailypulse_update.apk")
        if (targetFile.exists()) targetFile.delete()

        var conn: HttpURLConnection? = null
        try {
            var currentUrl = downloadUrl
            var redirects = 0
            while (redirects < 5) {
                conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                    instanceFollowRedirects = true
                    connectTimeout = 15_000
                    readTimeout = 30_000
                    setRequestProperty("User-Agent", "DailyPulse-Android/${BuildConfig.VERSION_NAME}")
                }
                val code = conn.responseCode
                if (code in listOf(301, 302, 303, 307, 308)) {
                    val loc = conn.getHeaderField("Location").orEmpty()
                    conn.disconnect()
                    if (!loc.startsWith("https://")) {
                        return@withContext Result.failure(SecurityException("Insecure redirect blocked"))
                    }
                    currentUrl = loc
                    redirects++
                } else {
                    break
                }
            }

            val finalConn = conn ?: return@withContext Result.failure(IllegalStateException("Connection failed"))
            if (finalConn.responseCode !in 200..299) {
                return@withContext Result.failure(IllegalStateException("Download failed (HTTP ${finalConn.responseCode})"))
            }
            val total = finalConn.contentLengthLong
            var downloaded = 0L
            finalConn.inputStream.use { input ->
                FileOutputStream(targetFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var read: Int
                    var lastPct = -1
                    while (input.read(buffer).also { read = it } != -1) {
                        output.write(buffer, 0, read)
                        downloaded += read
                        if (total > 0) {
                            val pct = ((downloaded * 100L) / total).toInt().coerceIn(0, 100)
                            if (pct != lastPct) {
                                lastPct = pct
                                onProgress(pct)
                            }
                        }
                    }
                    output.flush()
                }
            }

            // Verify APK/ZIP magic bytes (PK\x03\x04) before offering install
            if (targetFile.length() < 1024) {
                targetFile.delete()
                return@withContext Result.failure(IllegalStateException("Downloaded file is too small or corrupt."))
            }
            val header = ByteArray(4)
            targetFile.inputStream().use { it.read(header) }
            val isZip = header[0] == 0x50.toByte() && header[1] == 0x4B.toByte()
            if (!isZip) {
                targetFile.delete()
                return@withContext Result.failure(IllegalStateException("Downloaded file is not a valid APK package."))
            }
            onProgress(100)
            Result.success(targetFile)
        } catch (e: Exception) {
            targetFile.delete()
            Result.failure(e)
        } finally {
            conn?.disconnect()
        }
    }

    fun canRequestPackageInstalls(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.packageManager.canRequestPackageInstalls()
        } else true
    }

    fun openInstallPermissionSettings(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val intent = Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${context.packageName}")
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    /** Launches Android's standard APK installer to upgrade smoothly over the installed version. */
    fun launchApkInstaller(context: Context, apkFile: File): Boolean {
        return try {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", apkFile)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }
}
