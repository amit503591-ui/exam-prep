package com.example.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.cloud.AiStreamEvent
import com.example.cloud.AiStudyRepository
import com.example.ui.components.EditorialCard
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import java.io.File
import kotlin.math.max
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiTutorScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = LocalAppStrings.current
    val isHi = strings.isHindi
    val accents = LocalAccents.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val aiRepo = remember { AiStudyRepository() }

    var mode by remember { mutableStateOf("DOUBT") } // DOUBT or MAINS
    var replyLang by remember { mutableStateOf(if (isHi) "Hindi" else "English") }
    var doubtInput by remember { mutableStateOf("") }
    var attachedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    var mainsExam by remember { mutableStateOf("UPSC CSE") }
    var mainsPrompt by remember { mutableStateOf("") }
    var mainsAnswer by remember { mutableStateOf("") }

    var isLoading by remember { mutableStateOf(false) }
    var outputText by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }
    var usedFallbackNote by remember { mutableStateOf(false) }

    fun createCameraOutputUri(): Uri? {
        return try {
            val dir = File(context.cacheDir, "camera_doubts").apply { mkdirs() }
            val photoFile = File(dir, "doubt_${System.currentTimeMillis()}.jpg")
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                photoFile
            )
        } catch (e: Exception) {
            errorText = e.localizedMessage ?: "Unable to prepare camera file."
            null
        }
    }

    // Zero-permission Android Photo Picker (Play Policy compliant) for gallery/image upload
    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            decodeScaledBitmap(context, uri)
                .onSuccess {
                    attachedBitmap = it
                    errorText = null
                }
                .onFailure { err ->
                    errorText = err.localizedMessage ?: "Failed to load selected image."
                }
        }
    }

    // Full-resolution Camera capture via FileProvider
    val takePictureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success: Boolean ->
        val uri = pendingCameraUri
        if (success && uri != null) {
            decodeScaledBitmap(context, uri)
                .onSuccess {
                    attachedBitmap = it
                    errorText = null
                }
                .onFailure { err ->
                    errorText = err.localizedMessage ?: "Failed to read captured photo."
                }
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted: Boolean ->
        if (granted) {
            val uri = createCameraOutputUri()
            if (uri != null) {
                pendingCameraUri = uri
                takePictureLauncher.launch(uri)
            }
        } else {
            errorText = if (isHi) {
                "कैमरा अनुमति अस्वीकार की गई। कृपया सेटिंग्स से अनुमति दें या फ़ोटो अपलोड करें।"
            } else {
                "Camera permission denied. Enable it in Settings or use Upload Image instead."
            }
        }
    }

    fun launchCameraCapture() {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            val uri = createCameraOutputUri()
            if (uri != null) {
                pendingCameraUri = uri
                takePictureLauncher.launch(uri)
            }
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isHi) "AI डाउट सॉल्वर व मेन्स ग्रेडर" else "AI Doubt Solver & Mains Grader") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("ai_back_btn")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strings.back)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = mode == "DOUBT",
                        onClick = { mode = "DOUBT"; errorText = null },
                        label = { Text(if (isHi) "डाउट सॉल्वर" else "Doubt Solver") },
                        modifier = Modifier.testTag("ai_mode_doubt")
                    )
                    FilterChip(
                        selected = mode == "MAINS",
                        onClick = { mode = "MAINS"; errorText = null },
                        label = { Text(if (isHi) "मेन्स उत्तर मूल्यांकन" else "Mains Grader") },
                        modifier = Modifier.testTag("ai_mode_mains")
                    )
                }
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("English", "Hindi", "Bilingual").forEach { l ->
                        FilterChip(
                            selected = replyLang == l,
                            onClick = { replyLang = l },
                            label = { Text(l) }
                        )
                    }
                }
            }

            if (mode == "DOUBT") {
                item {
                    EditorialCard {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (isHi) "टेक्स्ट लिखें, फ़ोटो अपलोड करें या कैमरे से खींचें"
                                else "Ask via Text, Upload Image, or Capture Camera Photo",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            OutlinedTextField(
                                value = doubtInput,
                                onValueChange = { doubtInput = it },
                                label = {
                                    Text(
                                        if (isHi) "अपना प्रश्न लिखें (वैकल्पिक यदि फ़ोटो जोड़ी है)"
                                        else "Type your question (optional if photo attached)"
                                    )
                                },
                                minLines = 3,
                                modifier = Modifier.fillMaxWidth().testTag("ai_doubt_input")
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        photoPicker.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("ai_pick_photo_btn")
                                ) {
                                    Icon(Icons.Rounded.Image, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isHi) "अपलोड फ़ोटो" else "Upload")
                                }
                                OutlinedButton(
                                    onClick = ::launchCameraCapture,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("ai_camera_btn")
                                ) {
                                    Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isHi) "कैमरा" else "Camera")
                                }
                            }
                            attachedBitmap?.let { bmp ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            if (isHi) "संलग्न प्रश्न छवि" else "Attached Question Image",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        IconButton(
                                            onClick = { attachedBitmap = null },
                                            modifier = Modifier.testTag("ai_remove_photo_btn")
                                        ) {
                                            Icon(Icons.Rounded.Close, contentDescription = "Remove image")
                                        }
                                    }
                                    Image(
                                        bitmap = bmp.asImageBitmap(),
                                        contentDescription = "Selected or captured question image",
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(200.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                    )
                                }
                            }
                            Button(
                                onClick = {
                                    if (doubtInput.isBlank() && attachedBitmap == null) return@Button
                                    isLoading = true
                                    outputText = ""
                                    errorText = null
                                    usedFallbackNote = false
                                    scope.launch {
                                        aiRepo.solveDoubtStream(doubtInput, attachedBitmap, replyLang).collect { ev ->
                                            when (ev) {
                                                is AiStreamEvent.Chunk -> {
                                                    isLoading = false
                                                    outputText = ev.accumulatedText
                                                }
                                                is AiStreamEvent.Done -> {
                                                    isLoading = false
                                                    outputText = ev.finalText
                                                    usedFallbackNote = ev.usedFallback
                                                }
                                                is AiStreamEvent.Error -> {
                                                    isLoading = false
                                                    errorText = ev.message
                                                }
                                            }
                                        }
                                    }
                                },
                                enabled = !isLoading && (doubtInput.isNotBlank() || attachedBitmap != null),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("ai_solve_btn")
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text(if (isHi) "हल प्राप्त करें" else "Solve Step-by-Step")
                            }
                        }
                    }
                }
            } else {
                item {
                    EditorialCard {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf("UPSC CSE", "RPSC RAS", "UPPSC PCS").forEach { ex ->
                                    FilterChip(selected = mainsExam == ex, onClick = { mainsExam = ex }, label = { Text(ex) })
                                }
                            }
                            OutlinedTextField(
                                value = mainsPrompt,
                                onValueChange = { mainsPrompt = it },
                                label = { Text(if (isHi) "मुख्य परीक्षा प्रश्न" else "Mains Question") },
                                minLines = 2,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = mainsAnswer,
                                onValueChange = { mainsAnswer = it },
                                label = { Text(if (isHi) "अपना उत्तर लिखें (100–250 शब्द)" else "Write your descriptive answer") },
                                minLines = 5,
                                modifier = Modifier.fillMaxWidth().testTag("ai_mains_answer")
                            )
                            Button(
                                onClick = {
                                    isLoading = true
                                    outputText = ""
                                    errorText = null
                                    usedFallbackNote = false
                                    scope.launch {
                                        aiRepo.gradeMainsAnswerStream(mainsExam, mainsPrompt, mainsAnswer, 10, replyLang).collect { ev ->
                                            when (ev) {
                                                is AiStreamEvent.Chunk -> {
                                                    isLoading = false
                                                    outputText = ev.accumulatedText
                                                }
                                                is AiStreamEvent.Done -> {
                                                    isLoading = false
                                                    outputText = ev.finalText
                                                    usedFallbackNote = ev.usedFallback
                                                }
                                                is AiStreamEvent.Error -> {
                                                    isLoading = false
                                                    errorText = ev.message
                                                }
                                            }
                                        }
                                    }
                                },
                                enabled = !isLoading && mainsPrompt.isNotBlank() && mainsAnswer.isNotBlank(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("ai_grade_btn")
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text(if (isHi) "उत्तर जांचें व अंक दें" else "Grade My Answer")
                            }
                        }
                    }
                }
            }

            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator()
                        Spacer(Modifier.width(12.dp))
                        Text(if (isHi) "AI समाधान तैयार हो रहा है…" else "Solving your question…")
                    }
                }
            }

            errorText?.let { err ->
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = accents.roseSoft),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            err,
                            color = accents.rose,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            if (outputText.isNotBlank()) {
                item {
                    EditorialCard {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                if (usedFallbackNote) "AI Explanation (fast model)" else "AI Explanation",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = accents.saffronInk
                            )
                            Text(outputText, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

private fun decodeScaledBitmap(context: Context, uri: Uri, maxDim: Int = 1280): Result<Bitmap> = runCatching {
    val raw = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        val src = ImageDecoder.createSource(context.contentResolver, uri)
        ImageDecoder.decodeBitmap(src) { decoder, info, _ ->
            val largest = max(info.size.width, info.size.height)
            if (largest > maxDim) {
                val ratio = maxDim.toFloat() / largest.toFloat()
                decoder.setTargetSize(
                    (info.size.width * ratio).toInt().coerceAtLeast(1),
                    (info.size.height * ratio).toInt().coerceAtLeast(1)
                )
            }
            decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
            decoder.isMutableRequired = false
        }
    } else {
        @Suppress("DEPRECATION")
        val legacy = MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        val largest = max(legacy.width, legacy.height)
        if (largest > maxDim) {
            val ratio = maxDim.toFloat() / largest.toFloat()
            Bitmap.createScaledBitmap(
                legacy,
                (legacy.width * ratio).toInt().coerceAtLeast(1),
                (legacy.height * ratio).toInt().coerceAtLeast(1),
                true
            )
        } else legacy
    }
    raw
}
