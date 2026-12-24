package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.util.ContentLangMode
import com.example.util.ContentLangModeBar
import com.example.util.LocalAppStrings
import com.example.util.ReadingItem
import com.example.util.translateLabel

enum class ReaderThemePreset(
    val key: String,
    val labelEn: String,
    val labelHi: String,
    val bg: Color,
    val cardBg: Color,
    val fg: Color,
    val mutedFg: Color,
    val accent: Color,
    val border: Color
) {
    PAPER("paper", "Paper", "पेपर", Color(0xFFFDFBF6), Color(0xFFF4EFE4), Color(0xFF1E232A), Color(0xFF5A626D), Color(0xFFD9642E), Color(0xFFE3DAC7)),
    SEPIA("sepia", "Sepia", "सेपिया", Color(0xFFF7EBD3), Color(0xFFEDE0C4), Color(0xFF2D2216), Color(0xFF6B5640), Color(0xFFB4532A), Color(0xFFD7C6A5)),
    CRISP("crisp", "Crisp", "स्पष्ट", Color(0xFFFFFFFF), Color(0xFFF3F5F8), Color(0xFF14181F), Color(0xFF525B68), Color(0xFF17665B), Color(0xFFDDE3EC)),
    NIGHT("night", "Night", "रात्रि", Color(0xFF0F141B), Color(0xFF18202B), Color(0xFFECF1F7), Color(0xFF9AA8BA), Color(0xFFF29E63), Color(0xFF263242))
}

@Composable
fun ReadingModeScreen(
    items: List<ReadingItem>,
    initialIndex: Int,
    initialLangMode: ContentLangMode,
    isSpeaking: Boolean,
    onChangeLangMode: (ContentLangMode) -> Unit,
    onToggleBookmark: (ReadingItem) -> Unit,
    onSpeakItem: (ReadingItem, ContentLangMode) -> Unit,
    onStopSpeaking: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onClose() }
    val context = LocalContext.current
    val strings = LocalAppStrings.current

    var currentIndex by remember(items, initialIndex) {
        mutableIntStateOf(initialIndex.coerceIn(0, (items.size - 1).coerceAtLeast(0)))
    }
    var langMode by remember(initialLangMode) { mutableStateOf(initialLangMode) }
    var themePreset by remember { mutableStateOf(ReaderThemePreset.SEPIA) }
    var fontSizeSp by remember { mutableFloatStateOf(18f) }
    var relaxedSpacing by remember { mutableStateOf(true) }
    var showControls by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    LaunchedEffect(currentIndex) {
        scrollState.scrollTo(0)
    }

    val item = items.getOrNull(currentIndex) ?: run {
        onClose()
        return
    }
    val itemProgress = if (items.isEmpty()) 0f else (currentIndex + 1).toFloat() / items.size.toFloat()
    val lineHeightSp = if (relaxedSpacing) (fontSizeSp * 1.62f).sp else (fontSizeSp * 1.38f).sp

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("reading_mode_screen"),
        color = themePreset.bg,
        contentColor = themePreset.fg
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Minimal Distraction-Free Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("reader_close_btn")) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = strings.back,
                        tint = themePreset.fg
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.readingModeTitle,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = themePreset.fg,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${currentIndex + 1} / ${items.size} · ${strings.translateLabel(item.badge)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = themePreset.mutedFg,
                        maxLines = 1
                    )
                }
                IconButton(
                    onClick = {
                        if (isSpeaking) onStopSpeaking() else onSpeakItem(item, langMode)
                    },
                    modifier = Modifier.testTag("reader_tts_btn")
                ) {
                    Icon(
                        if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.GraphicEq,
                        contentDescription = strings.listenBrief,
                        tint = if (isSpeaking) themePreset.accent else themePreset.fg
                    )
                }
                IconButton(
                    onClick = { showControls = !showControls },
                    modifier = Modifier.testTag("reader_appearance_btn")
                ) {
                    Icon(
                        Icons.Rounded.TextFields,
                        contentDescription = strings.readerSettingsLabel,
                        tint = if (showControls) themePreset.accent else themePreset.fg
                    )
                }
            }

            // Smooth reading progress bar
            LinearProgressIndicator(
                progress = { itemProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp),
                color = themePreset.accent,
                trackColor = themePreset.border.copy(alpha = 0.45f)
            )

            // Collapsible Reader Customization Drawer
            AnimatedVisibility(visible = showControls) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(themePreset.cardBg)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Language selector: EN | हिं | EN+हिं
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.languageTitle,
                            style = MaterialTheme.typography.labelLarge,
                            color = themePreset.fg
                        )
                        ContentLangModeBar(
                            selected = langMode,
                            onSelect = {
                                langMode = it
                                onChangeLangMode(it)
                            }
                        )
                    }

                    // Paper Theme Selector
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ReaderThemePreset.entries.forEach { preset ->
                            val selected = preset == themePreset
                            Surface(
                                onClick = { themePreset = preset },
                                shape = RoundedCornerShape(10.dp),
                                color = preset.bg,
                                border = BorderStroke(
                                    width = if (selected) 2.dp else 1.dp,
                                    color = if (selected) preset.accent else preset.border
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("reader_theme_${preset.key}")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = if (strings.isHindi) preset.labelHi else preset.labelEn,
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = preset.fg
                                    )
                                }
                            }
                        }
                    }

                    // Font Size & Spacing Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                onClick = { fontSizeSp = (fontSizeSp - 2f).coerceAtLeast(14f) },
                                shape = RoundedCornerShape(8.dp),
                                color = themePreset.bg,
                                border = BorderStroke(1.dp, themePreset.border),
                                modifier = Modifier.height(48.dp).testTag("reader_font_dec")
                            ) {
                                Box(Modifier.padding(horizontal = 14.dp), contentAlignment = Alignment.Center) {
                                    Text("A−", color = themePreset.fg, fontWeight = FontWeight.Bold)
                                }
                            }
                            Text(
                                text = "${fontSizeSp.toInt()}sp",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelLarge,
                                color = themePreset.mutedFg
                            )
                            Surface(
                                onClick = { fontSizeSp = (fontSizeSp + 2f).coerceAtLeast(14f).coerceAtMost(28f) },
                                shape = RoundedCornerShape(8.dp),
                                color = themePreset.bg,
                                border = BorderStroke(1.dp, themePreset.border),
                                modifier = Modifier.height(48.dp).testTag("reader_font_inc")
                            ) {
                                Box(Modifier.padding(horizontal = 14.dp), contentAlignment = Alignment.Center) {
                                    Text("A+", color = themePreset.fg, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Surface(
                            onClick = { relaxedSpacing = !relaxedSpacing },
                            shape = RoundedCornerShape(8.dp),
                            color = if (relaxedSpacing) themePreset.accent else themePreset.bg,
                            border = BorderStroke(1.dp, if (relaxedSpacing) themePreset.accent else themePreset.border),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Box(Modifier.padding(horizontal = 12.dp), contentAlignment = Alignment.Center) {
                                Text(
                                    text = if (relaxedSpacing) {
                                        if (strings.isHindi) "खुला स्पेसिंग" else "Relaxed"
                                    } else {
                                        if (strings.isHindi) "कॉम्पैक्ट" else "Compact"
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (relaxedSpacing) Color.White else themePreset.fg
                                )
                            }
                        }
                    }
                }
            }

            // Main Reading Canvas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 22.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Badge & Metadata
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(themePreset.accent.copy(alpha = 0.14f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = strings.translateLabel(item.badge),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = themePreset.accent
                        )
                    }
                    if (item.metaLine.isNotBlank()) {
                        Text(
                            text = item.metaLine,
                            style = MaterialTheme.typography.labelSmall,
                            color = themePreset.mutedFg,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // English Section
                if (langMode == ContentLangMode.EN || langMode == ContentLangMode.BOTH) {
                    if (langMode == ContentLangMode.BOTH) {
                        Text(
                            text = "ENGLISH",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = themePreset.accent
                        )
                    }
                    Text(
                        text = item.titleEn,
                        fontSize = (fontSizeSp + 4f).sp,
                        lineHeight = (fontSizeSp + 11f).sp,
                        fontWeight = FontWeight.Bold,
                        color = themePreset.fg
                    )
                    Text(
                        text = item.bodyEn,
                        fontSize = fontSizeSp.sp,
                        lineHeight = lineHeightSp,
                        color = themePreset.fg
                    )
                }

                if (langMode == ContentLangMode.BOTH) {
                    HorizontalDivider(color = themePreset.border, thickness = 1.dp)
                }

                // Hindi Section
                if (langMode == ContentLangMode.HI || langMode == ContentLangMode.BOTH) {
                    if (langMode == ContentLangMode.BOTH) {
                        Text(
                            text = "हिंदी (HINDI)",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = themePreset.accent
                        )
                    }
                    Text(
                        text = item.titleHi,
                        fontSize = (fontSizeSp + 4f).sp,
                        lineHeight = (fontSizeSp + 12f).sp,
                        fontWeight = FontWeight.Bold,
                        color = themePreset.fg
                    )
                    Text(
                        text = item.bodyHi,
                        fontSize = fontSizeSp.sp,
                        lineHeight = lineHeightSp,
                        color = themePreset.fg
                    )
                }

                // Highlighted Key Formula / Tip / Mnemonic Box
                val tipText = when (langMode) {
                    ContentLangMode.HI -> item.extraTipHi.ifBlank { item.extraTipEn }
                    ContentLangMode.EN -> item.extraTipEn.ifBlank { item.extraTipHi }
                    ContentLangMode.BOTH -> if (item.extraTipHi.isNotBlank() && item.extraTipHi != item.extraTipEn) {
                        "${item.extraTipEn}\n${item.extraTipHi}"
                    } else item.extraTipEn
                }
                if (tipText.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(themePreset.cardBg)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = tipText,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = (fontSizeSp - 2f).coerceAtLeast(13f).sp,
                            lineHeight = (fontSizeSp + 4f).sp,
                            fontWeight = FontWeight.SemiBold,
                            color = themePreset.accent
                        )
                    }
                }

                if (item.officialUrl.startsWith("https://")) {
                    TextButton(
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.officialUrl)))
                            }
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = null,
                            tint = themePreset.accent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(strings.officialPortalBtn, color = themePreset.accent)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Bottom Navigation & Action Strip
            HorizontalDivider(color = themePreset.border, thickness = 0.75.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(themePreset.cardBg)
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { if (currentIndex > 0) currentIndex-- },
                    enabled = currentIndex > 0,
                    modifier = Modifier.testTag("reader_prev_btn")
                ) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = strings.prevQuestion,
                        tint = if (currentIndex > 0) themePreset.fg else themePreset.mutedFg.copy(alpha = 0.4f)
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(onClick = { onToggleBookmark(item) }) {
                        Icon(
                            if (item.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = strings.saved,
                            tint = if (item.isBookmarked) themePreset.accent else themePreset.fg
                        )
                    }
                    IconButton(
                        onClick = {
                            val combined = buildShareText(item, langMode)
                            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            cm.setPrimaryClip(ClipData.newPlainText(item.titleEn, combined))
                            Toast.makeText(context, strings.copiedLabel, Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = strings.copyQuoteLabel, tint = themePreset.fg)
                    }
                    IconButton(
                        onClick = {
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, buildShareText(item, langMode))
                            }
                            context.startActivity(Intent.createChooser(sendIntent, strings.share))
                        }
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = strings.share, tint = themePreset.fg)
                    }
                }

                IconButton(
                    onClick = { if (currentIndex < items.lastIndex) currentIndex++ },
                    enabled = currentIndex < items.lastIndex,
                    modifier = Modifier.testTag("reader_next_btn")
                ) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = strings.nextQuestion,
                        tint = if (currentIndex < items.lastIndex) themePreset.fg else themePreset.mutedFg.copy(alpha = 0.4f)
                    )
                }
            }
        }
    }
}

private fun buildShareText(item: ReadingItem, mode: ContentLangMode): String = buildString {
    if (mode == ContentLangMode.EN || mode == ContentLangMode.BOTH) {
        append(item.titleEn).append("\n").append(item.bodyEn)
    }
    if (mode == ContentLangMode.BOTH) append("\n\n────────\n\n")
    if (mode == ContentLangMode.HI || mode == ContentLangMode.BOTH) {
        append(item.titleHi).append("\n").append(item.bodyHi)
    }
    if (item.extraTipEn.isNotBlank()) append("\n\n").append(item.extraTipEn)
    append("\n\n— DailyPulse")
}
