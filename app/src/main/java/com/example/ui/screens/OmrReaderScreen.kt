package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.RotateRight
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.data.local.QuestionPaperEntity
import com.example.ui.MainViewModel
import com.example.ui.components.EditorialCard
import com.example.ui.components.TagPill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import com.example.util.BubbleStatus
import com.example.util.OmrCropMargins
import com.example.util.OmrExamPreset
import com.example.util.OmrRowResult
import com.example.util.OmrSheetAnalyzer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun OmrReaderScreen(
    papers: List<QuestionPaperEntity>,
    onLoadPaperAnswerKey: suspend (paperId: String) -> Map<Int, Int>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val accents = LocalAccents.current

    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var rowCount by remember { mutableIntStateOf(10) }
    var topPct by remember { mutableFloatStateOf(0.10f) }
    var bottomPct by remember { mutableFloatStateOf(0.06f) }
    var leftPct by remember { mutableFloatStateOf(0.08f) }
    var rightPct by remember { mutableFloatStateOf(0.08f) }
    var fillThreshold by remember { mutableFloatStateOf(0.28f) }

    var detectedRows by remember { mutableStateOf<List<OmrRowResult>>(emptyList()) }
    var isScanning by remember { mutableStateOf(false) }
    var statusMsg by remember { mutableStateOf("Upload a sheet photo or capture one with the camera to begin.") }

    var keyText by remember { mutableStateOf("") }
    val answerKey = remember { mutableStateMapOf<Int, Int>() }
    var selectedPreset by remember { mutableStateOf(OmrExamPreset.presets[2]) } // RPSC CI default
    var customRight by remember { mutableStateOf("1") }
    var customNeg by remember { mutableStateOf("0.33") }
    var useCustomScheme by remember { mutableStateOf(false) }

    var tempPhotoUri by remember { mutableStateOf<Uri?>(null) }

    fun createCaptureUri(): Uri {
        val dir = File(context.cacheDir, "digests").apply { mkdirs() }
        val file = File(dir, "omr_capture.jpg")
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }

    fun runScan(targetBitmap: Bitmap?) {
        val bmp = targetBitmap ?: return
        isScanning = true
        scope.launch {
            val margins = OmrCropMargins(leftPct, topPct, rightPct, bottomPct)
            val rows = withContext(Dispatchers.Default) {
                OmrSheetAnalyzer.detectBubbles(bmp, rowCount, 4, margins, fillThreshold)
            }
            detectedRows = rows
            val filled = rows.count { it.status == BubbleStatus.SINGLE }
            val blanks = rows.count { it.status == BubbleStatus.BLANK }
            val doubles = rows.count { it.status == BubbleStatus.DOUBLE }
            statusMsg = "Scanned $rowCount Qs: $filled marked, $blanks blank, $doubles double. Review rows below."
            isScanning = false
        }
    }

    fun loadUri(uri: Uri) {
        scope.launch {
            val loaded = withContext(Dispatchers.IO) {
                OmrSheetAnalyzer.loadScaledBitmap(context, uri)
            }
            if (loaded != null) {
                bitmap = loaded
                runScan(loaded)
            } else {
                statusMsg = "Could not open image. Please choose a clear JPG/PNG photo."
            }
        }
    }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> if (uri != null) loadUri(uri) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        val uri = tempPhotoUri
        if (success && uri != null) loadUri(uri)
    }

    val cameraPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val uri = createCaptureUri()
            tempPhotoUri = uri
            cameraLauncher.launch(uri)
        } else {
            statusMsg = "Camera permission denied — you can still upload any photo from your gallery."
        }
    }

    val effectiveRight = if (useCustomScheme) (customRight.toDoubleOrNull() ?: 1.0) else selectedPreset.marksPerCorrect
    val effectiveNeg = if (useCustomScheme) (customNeg.toDoubleOrNull() ?: 0.0) else selectedPreset.negativeMark

    val report = remember(detectedRows, answerKey.toMap(), effectiveRight, effectiveNeg) {
        if (detectedRows.isEmpty()) null
        else OmrSheetAnalyzer.scoreOmr(detectedRows, answerKey.toMap(), effectiveRight, effectiveNeg)
    }

    val optLabels = listOf("A", "B", "C", "D")

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("omr_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(LocalAppStrings.current.omrTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    "Scan bubbles, verify with answer key & calculate marks",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Upload / Camera Card
            item {
                EditorialCard {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("1. Load OMR Sheet Image", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(statusMsg, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("omr_upload_button")
                            ) {
                                Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Upload")
                            }
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        val uri = createCaptureUri()
                                        tempPhotoUri = uri
                                        cameraLauncher.launch(uri)
                                    } else {
                                        cameraPermLauncher.launch(Manifest.permission.CAMERA)
                                    }
                                },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("omr_camera_button")
                            ) {
                                Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Camera")
                            }
                        }
                        if (bitmap != null) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        val current = bitmap ?: return@OutlinedButton
                                        val rotated = OmrSheetAnalyzer.rotateBitmap(current, 90f)
                                        bitmap = rotated
                                        runScan(rotated)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.RotateRight, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Rotate 90°")
                                }
                                Button(
                                    onClick = { runScan(bitmap) },
                                    enabled = !isScanning,
                                    colors = ButtonDefaults.buttonColors(containerColor = accents.teal, contentColor = Color.White),
                                    modifier = Modifier.weight(1f).testTag("omr_rescan_button")
                                ) {
                                    Icon(Icons.Rounded.AutoFixHigh, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(if (isScanning) "Scanning…" else "Re-Scan")
                                }
                            }
                        }
                    }
                }
            }

            // Live Photo + Detected Grid Overlay
            bitmap?.let { bmp ->
                item {
                    val ratio = (bmp.width.toFloat() / bmp.height.coerceAtLeast(1).toFloat()).coerceIn(0.45f, 1.8f)
                    EditorialCard {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Detected Grid Preview", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(ratio)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.Black)
                            ) {
                                Image(
                                    bitmap = bmp.asImageBitmap(),
                                    contentDescription = "OMR sheet preview",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.FillBounds
                                )
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val gx = size.width * leftPct
                                    val gy = size.height * topPct
                                    val gw = size.width * (1f - leftPct - rightPct).coerceAtLeast(0.1f)
                                    val gh = size.height * (1f - topPct - bottomPct).coerceAtLeast(0.1f)
                                    drawRect(
                                        color = Color(0xFF00E5FF),
                                        topLeft = Offset(gx, gy),
                                        size = Size(gw, gh),
                                        style = Stroke(width = 3f)
                                    )
                                    val cellW = gw / 4f
                                    val cellH = gh / rowCount.coerceAtLeast(1).toFloat()
                                    detectedRows.forEachIndexed { rIdx, row ->
                                        val cy = gy + (rIdx + 0.5f) * cellH
                                        if (row.status == BubbleStatus.SINGLE && row.selectedOption != null) {
                                            val cx = gx + (row.selectedOption + 0.5f) * cellW
                                            val keyOpt = answerKey[row.questionNumber]
                                            val dotColor = when {
                                                keyOpt == null -> Color(0xFF00E676)
                                                row.selectedOption == keyOpt -> Color(0xFF00E676)
                                                else -> Color(0xFFFF5252)
                                            }
                                            drawCircle(
                                                color = dotColor,
                                                radius = (minOf(cellW, cellH) * 0.30f).coerceAtLeast(4f),
                                                center = Offset(cx, cy),
                                                style = Stroke(width = 3f)
                                            )
                                        } else if (row.status == BubbleStatus.DOUBLE) {
                                            drawRect(
                                                color = Color(0xFFFFAB00),
                                                topLeft = Offset(gx, gy + rIdx * cellH),
                                                size = Size(gw, cellH),
                                                style = Stroke(width = 2.5f)
                                            )
                                        }
                                    }
                                }
                            }
                            Text("Questions on sheet: $rowCount", style = MaterialTheme.typography.labelLarge)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(listOf(5, 10, 20, 25, 50, 100)) { cnt ->
                                    FilterChip(
                                        selected = rowCount == cnt,
                                        onClick = { rowCount = cnt; runScan(bitmap) },
                                        label = { Text("$cnt Qs") }
                                    )
                                }
                            }
                            CropSlider("Top Margin", topPct) { topPct = it }
                            CropSlider("Bottom Margin", bottomPct) { bottomPct = it }
                            CropSlider("Left Margin", leftPct) { leftPct = it }
                            CropSlider("Right Margin", rightPct) { rightPct = it }
                            CropSlider("Bubble Darkness Threshold", fillThreshold, 0.12f..0.65f) { fillThreshold = it }
                        }
                    }
                }
            }

            // Answer Key Input Card
            item {
                EditorialCard {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("2. Answer Key (Paste or Load Paper)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        OutlinedTextField(
                            value = keyText,
                            onValueChange = { keyText = it },
                            label = { Text("e.g. ABCDACBD or 1:A 2:C 3:B") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth().testTag("omr_key_input")
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    val parsed = OmrSheetAnalyzer.parseAnswerKeyText(keyText, rowCount)
                                    answerKey.clear()
                                    answerKey.putAll(parsed)
                                    statusMsg = "Loaded ${parsed.size} answer-key entries."
                                },
                                modifier = Modifier.weight(1f).height(44.dp).testTag("omr_apply_key_button")
                            ) {
                                Text("Apply Key")
                            }
                            OutlinedButton(
                                onClick = {
                                    if (detectedRows.isEmpty()) {
                                        detectedRows = (1..rowCount).map {
                                            OmrRowResult(it, listOf(0f, 0f, 0f, 0f), BubbleStatus.BLANK, null)
                                        }
                                    }
                                    statusMsg = "Manual OMR grid ready for $rowCount questions."
                                },
                                modifier = Modifier.weight(1f).height(44.dp)
                            ) {
                                Text("Manual Grid")
                            }
                        }
                        if (papers.isNotEmpty()) {
                            Text("Or load key from built-in DailyPulse paper:", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(papers.take(8), key = { it.id }) { p ->
                                    FilterChip(
                                        selected = false,
                                        onClick = {
                                            scope.launch {
                                                val key = onLoadPaperAnswerKey(p.id)
                                                if (key.isNotEmpty()) {
                                                    rowCount = key.size
                                                    answerKey.clear()
                                                    answerKey.putAll(key)
                                                    keyText = (1..key.size).joinToString("") { q -> optLabels.getOrElse(key[q] ?: 0) { "A" } }
                                                    if (bitmap != null) runScan(bitmap)
                                                    else detectedRows = (1..rowCount).map { OmrRowResult(it, listOf(0f, 0f, 0f, 0f), BubbleStatus.BLANK, null) }
                                                    statusMsg = "Loaded ${key.size}-Q key from ${p.title}"
                                                }
                                            }
                                        },
                                        label = { Text(p.title.take(22)) }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Marking Scheme & Score Report
            item {
                EditorialCard {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("3. Exam Pattern & Marks Report", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(OmrExamPreset.presets) { preset ->
                                FilterChip(
                                    selected = !useCustomScheme && selectedPreset.name == preset.name,
                                    onClick = { useCustomScheme = false; selectedPreset = preset },
                                    label = { Text("${preset.name} (+${MainViewModel.formatScore(preset.marksPerCorrect)}/−${MainViewModel.formatScore(preset.negativeMark)})") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = accents.saffronSoft,
                                        selectedLabelColor = accents.saffronInk
                                    )
                                )
                            }
                            item {
                                FilterChip(
                                    selected = useCustomScheme,
                                    onClick = { useCustomScheme = true },
                                    label = { Text("Custom") }
                                )
                            }
                        }
                        if (useCustomScheme) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(value = customRight, onValueChange = { customRight = it }, label = { Text("+ Marks") }, singleLine = true, modifier = Modifier.weight(1f))
                                OutlinedTextField(value = customNeg, onValueChange = { customNeg = it }, label = { Text("− Penalty") }, singleLine = true, modifier = Modifier.weight(1f))
                            }
                        }

                        report?.let { r ->
                            Surface(shape = RoundedCornerShape(16.dp), color = accents.heroTint, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        Column {
                                            Text("NET OMR SCORE", style = MaterialTheme.typography.labelSmall, color = Color(0xFFF6D28B))
                                            Text(
                                                "${MainViewModel.formatScore(r.netScore)} / ${MainViewModel.formatScore(r.maxMarks)} (${r.scorePercent}%)",
                                                style = MaterialTheme.typography.titleLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                            Text(
                                                "+${MainViewModel.formatScore(r.positiveMarks)} right · −${MainViewModel.formatScore(r.negativePenalty)} penalty",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White.copy(alpha = 0.8f)
                                            )
                                        }
                                        IconButton(onClick = {
                                            val share = "DailyPulse OMR Score Report\n" +
                                                "Net Score: ${MainViewModel.formatScore(r.netScore)}/${MainViewModel.formatScore(r.maxMarks)} (${r.scorePercent}%)\n" +
                                                "Correct: ${r.correct} | Wrong: ${r.wrong} | Blank: ${r.blank} | Double: ${r.doubleMarked}\n" +
                                                "Accuracy: ${r.accuracyPercent}% | Pattern: +${MainViewModel.formatScore(effectiveRight)} / −${MainViewModel.formatScore(effectiveNeg)}"
                                            val send = Intent(Intent.ACTION_SEND).apply {
                                                type = "text/plain"
                                                putExtra(Intent.EXTRA_TEXT, share)
                                            }
                                            context.startActivity(Intent.createChooser(send, "Share OMR Score"))
                                        }) {
                                            Icon(Icons.Rounded.Share, contentDescription = "Share OMR score", tint = Color.White)
                                        }
                                    }
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        OmrKpi("Correct", "${r.correct}", Color(0xFF7BE0C3), Modifier.weight(1f))
                                        OmrKpi("Wrong", "${r.wrong}", Color(0xFFF5A078), Modifier.weight(1f))
                                        OmrKpi("Blank", "${r.blank}", Color.White, Modifier.weight(1f))
                                        OmrKpi("Acc.", "${r.accuracyPercent}%", Color(0xFFF6D28B), Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Row-by-row Verification & Manual Override
            if (detectedRows.isNotEmpty()) {
                item {
                    Text(
                        "4. Verify Detected Bubbles & Answer Key (${detectedRows.size} Qs)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(detectedRows, key = { it.questionNumber }) { row ->
                    val keyOpt = answerKey[row.questionNumber]
                    val matchState = when {
                        keyOpt == null -> "NO_KEY"
                        row.status == BubbleStatus.BLANK -> "BLANK"
                        row.status == BubbleStatus.DOUBLE -> "DOUBLE"
                        row.selectedOption == keyOpt -> "CORRECT"
                        else -> "WRONG"
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(
                            1.dp,
                            when (matchState) {
                                "CORRECT" -> accents.teal
                                "WRONG", "DOUBLE" -> accents.saffron
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Q${row.questionNumber}", fontWeight = FontWeight.Bold, fontFamily = JetBrainsMonoFontFamily, modifier = Modifier.width(44.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    optLabels.forEachIndexed { idx, lbl ->
                                        val isPicked = row.status == BubbleStatus.SINGLE && row.selectedOption == idx
                                        Box(
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clip(CircleShape)
                                                .background(if (isPicked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainer)
                                                .clickable {
                                                    detectedRows = detectedRows.map {
                                                        if (it.questionNumber == row.questionNumber) {
                                                            it.copy(
                                                                status = BubbleStatus.SINGLE,
                                                                selectedOption = idx,
                                                                isManualOverride = true
                                                            )
                                                        } else it
                                                    }
                                                },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                lbl,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isPicked) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(if (row.status == BubbleStatus.BLANK) accents.goldSoft else MaterialTheme.colorScheme.surfaceContainer)
                                            .clickable {
                                                detectedRows = detectedRows.map {
                                                    if (it.questionNumber == row.questionNumber) {
                                                        it.copy(status = BubbleStatus.BLANK, selectedOption = null, isManualOverride = true)
                                                    } else it
                                                }
                                            },
                                        contentAlignment = Alignment.Center
                                    ) { Text("—", fontWeight = FontWeight.Bold) }
                                }
                                // Key pill tap cycles A -> B -> C -> D
                                TagPill(
                                    text = "Key: ${if (keyOpt != null) optLabels[keyOpt] else "?"}",
                                    containerColor = when (matchState) {
                                        "CORRECT" -> accents.tealSoft
                                        "WRONG", "DOUBLE" -> accents.saffronSoft
                                        else -> MaterialTheme.colorScheme.surfaceContainer
                                    },
                                    contentColor = when (matchState) {
                                        "CORRECT" -> accents.tealInk
                                        "WRONG", "DOUBLE" -> accents.saffronInk
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = when (matchState) {
                                        "CORRECT" -> "✓ Correct"
                                        "WRONG" -> "✗ Wrong"
                                        "DOUBLE" -> "⚠ Double-marked (counts wrong)"
                                        "BLANK" -> "Skipped"
                                        else -> "Tap key chip to set"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (matchState == "CORRECT") accents.tealInk else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    optLabels.forEachIndexed { idx, lbl ->
                                        val isKey = keyOpt == idx
                                        Text(
                                            text = lbl,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (isKey) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isKey) accents.tealInk else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(if (isKey) accents.tealSoft else Color.Transparent)
                                                .clickable { answerKey[row.questionNumber] = idx }
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun CropSlider(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float> = 0f..0.40f,
    onChange: (Float) -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, style = MaterialTheme.typography.labelSmall, modifier = Modifier.width(116.dp))
        Slider(value = value, onValueChange = onChange, valueRange = range, modifier = Modifier.weight(1f))
        Text("${(value * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFontFamily, modifier = Modifier.width(34.dp))
    }
}

@Composable
private fun OmrKpi(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White.copy(alpha = 0.1f))
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, fontFamily = JetBrainsMonoFontFamily, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.78f))
    }
}
