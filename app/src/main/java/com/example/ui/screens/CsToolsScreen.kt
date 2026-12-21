package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.CpuSchedulerTab
import com.example.ui.components.SqlSandboxTab
import com.example.ui.theme.LocalAccents
import com.example.util.LocalAppStrings
import kotlin.math.pow

@Composable
fun CsToolsScreen(
    onBack: () -> Unit,
    onStartGrammarQuiz: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val accents = LocalAccents.current
    val tabs = listOf("Base Conv.", "IPv4 Subnet", "Logic Gates", "SQL Lab", "CPU Sched.", "Grammar Quiz")
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("cs_tools_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text(LocalAppStrings.current.csToolsTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    "Offline RPSC Computer Instructor calculators & quiz drills",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tabs.indices.toList()) { idx ->
                FilterChip(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    label = { Text(tabs[idx]) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = accents.saffronSoft,
                        selectedLabelColor = accents.saffronInk
                    ),
                    modifier = Modifier.testTag("cs_tool_tab_$idx")
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                when (selectedTab) {
                    0 -> BaseConverterCard()
                    1 -> SubnetCalculatorCard()
                    2 -> LogicGateSimulatorCard()
                    3 -> SqlSandboxTab()
                    4 -> CpuSchedulerTab()
                    else -> GrammarDrillsCard(onStartGrammarQuiz = onStartGrammarQuiz)
                }
            }
        }
    }
}

@Composable
private fun BaseConverterCard() {
    val accents = LocalAccents.current
    var input by remember { mutableStateOf("42") }
    var inputBase by remember { mutableIntStateOf(10) }
    val bases = listOf(2 to "BIN (2)", 8 to "OCT (8)", 10 to "DEC (10)", 16 to "HEX (16)")

    val parsed = remember(input, inputBase) {
        input.trim().removePrefix("0x").removePrefix("0X").removePrefix("0b").takeIf { it.isNotEmpty() }
            ?.toLongOrNull(inputBase)
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Number System Converter", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                "Instant offline conversion for Binary, Octal, Decimal, Hex & 8-bit 2's Complement.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(bases) { (base, label) ->
                    FilterChip(
                        selected = inputBase == base,
                        onClick = { inputBase = base },
                        label = { Text(label) }
                    )
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = { input = it.uppercase() },
                label = { Text("Enter base-$inputBase value") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("base_converter_input")
            )

            if (parsed == null) {
                Text(
                    "Enter a valid base-$inputBase integer (e.g. 101010 for BIN, 42 for DEC, 2A for HEX).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            } else {
                val bin = java.lang.Long.toBinaryString(parsed)
                val oct = java.lang.Long.toOctalString(parsed)
                val hex = java.lang.Long.toHexString(parsed).uppercase()
                val twos8 = (parsed and 0xFF).toInt().let {
                    Integer.toBinaryString(it).padStart(8, '0')
                }
                val signed8 = (parsed and 0xFF).toByte().toInt()

                ResultRow("Binary (Base 2)", bin)
                ResultRow("Octal (Base 8)", oct)
                ResultRow("Decimal (Base 10)", parsed.toString())
                ResultRow("Hexadecimal (Base 16)", "0x$hex")
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                ResultRow("8-bit Binary (Low byte)", "${twos8.substring(0, 4)} ${twos8.substring(4)}")
                ResultRow("Signed 8-bit (2's Comp.)", signed8.toString())

                if (parsed >= 0 && parsed <= 1024) {
                    val steps = buildList {
                        var n = parsed
                        if (n == 0L) add("0 ÷ 2 = 0 (rem 0)")
                        while (n > 0L) {
                            add("$n ÷ 2 = ${n / 2}  (rem ${n % 2})")
                            n /= 2
                        }
                    }.take(10)
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = accents.tealSoft
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                            Text(
                                "Division-by-2 Steps (read remainders bottom → top):",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = accents.tealInk
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            steps.forEach {
                                Text(it, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace, color = accents.tealInk)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubnetCalculatorCard() {
    val accents = LocalAccents.current
    var ipText by remember { mutableStateOf("192.168.10.25") }
    var cidr by remember { mutableIntStateOf(26) }

    val parsedIp = remember(ipText) {
        val parts = ipText.trim().split(".")
        if (parts.size != 4) null
        else {
            val octets = parts.mapNotNull { it.toIntOrNull() }
            if (octets.size == 4 && octets.all { it in 0..255 }) {
                octets.fold(0L) { acc, o -> (acc shl 8) or o.toLong() }
            } else null
        }
    }

    fun Long.toIpString(): String =
        "${(this shr 24) and 255}.${(this shr 16) and 255}.${(this shr 8) and 255}.${this and 255}"

    fun Long.toBinMask(): String = (3 downTo 0).joinToString(".") { shift ->
        ((this shr (shift * 8)) and 255).toString(2).padStart(8, '0')
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("IPv4 Subnet & CIDR Calculator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = ipText,
                onValueChange = { ipText = it },
                label = { Text("IPv4 Address") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("subnet_ip_input")
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Prefix Length (CIDR)", style = MaterialTheme.typography.labelLarge)
                Text("/$cidr", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = accents.saffronInk)
            }
            Slider(
                value = cidr.toFloat(),
                onValueChange = { cidr = it.toInt() },
                valueRange = 8f..32f
            )

            if (parsedIp == null) {
                Text("Enter a valid IPv4 address (e.g. 192.168.1.10).", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            } else {
                val mask = if (cidr == 0) 0L else (0xFFFFFFFFL shl (32 - cidr)) and 0xFFFFFFFFL
                val wildcard = mask.inv() and 0xFFFFFFFFL
                val network = parsedIp and mask
                val broadcast = network or wildcard
                val hostBits = 32 - cidr
                val totalAddrs = 2.0.pow(hostBits).toLong()
                val usableHosts = when {
                    cidr == 32 -> 1L
                    cidr == 31 -> 2L
                    else -> (totalAddrs - 2).coerceAtLeast(0L)
                }
                val firstUsable = if (hostBits >= 2) network + 1 else network
                val lastUsable = if (hostBits >= 2) broadcast - 1 else broadcast
                val firstOctet = ((parsedIp shr 24) and 255).toInt()
                val secondOctet = ((parsedIp shr 16) and 255).toInt()
                val ipClass = when (firstOctet) {
                    in 1..126 -> "Class A"
                    127 -> "Loopback"
                    in 128..191 -> "Class B"
                    in 192..223 -> "Class C"
                    in 224..239 -> "Class D (Multicast)"
                    else -> "Class E (Experimental)"
                }
                val isPrivate = (firstOctet == 10) ||
                    (firstOctet == 172 && secondOctet in 16..31) ||
                    (firstOctet == 192 && secondOctet == 168)

                ResultRow("Subnet Mask", mask.toIpString())
                ResultRow("Wildcard Mask", wildcard.toIpString())
                ResultRow("Network ID", network.toIpString())
                ResultRow("First Usable IP", firstUsable.toIpString())
                ResultRow("Last Usable IP", lastUsable.toIpString())
                ResultRow("Broadcast IP", broadcast.toIpString())
                ResultRow("Usable Hosts", "$usableHosts  (2^$hostBits − 2)")
                ResultRow("Class / Scope", "$ipClass · ${if (isPrivate) "Private (RFC 1918)" else "Public"}")

                Surface(shape = RoundedCornerShape(12.dp), color = accents.saffronSoft) {
                    Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                        Text("Binary Mask", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = accents.saffronInk)
                        Text(mask.toBinMask(), style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace, color = accents.saffronInk)
                    }
                }
            }
        }
    }
}

@Composable
private fun LogicGateSimulatorCard() {
    val accents = LocalAccents.current
    var inputA by remember { mutableStateOf(true) }
    var inputB by remember { mutableStateOf(false) }

    val gates = listOf(
        Triple("AND", "A · B", inputA && inputB),
        Triple("OR", "A + B", inputA || inputB),
        Triple("NOT A", "A'", !inputA),
        Triple("NAND", "(A · B)'", !(inputA && inputB)),
        Triple("NOR", "(A + B)'", !(inputA || inputB)),
        Triple("XOR", "A ⊕ B", inputA xor inputB),
        Triple("XNOR", "(A ⊕ B)'", !(inputA xor inputB))
    )

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Logic Gate & Truth Table Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Input A = ${if (inputA) 1 else 0}", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(checked = inputA, onCheckedChange = { inputA = it })
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Input B = ${if (inputB) 1 else 0}", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(checked = inputB, onCheckedChange = { inputB = it })
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            gates.forEach { (name, expr, out) ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(expr, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = FontFamily.Monospace)
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (out) accents.tealSoft else MaterialTheme.colorScheme.surfaceContainer
                    ) {
                        Text(
                            text = if (out) "1 (HIGH)" else "0 (LOW)",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (out) accents.tealInk else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Surface(shape = RoundedCornerShape(12.dp), color = accents.goldSoft) {
                Text(
                    "Exam Fact: NAND and NOR are Universal Gates — any Boolean function can be built using only NAND or only NOR gates.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun GrammarDrillsCard(onStartGrammarQuiz: (String) -> Unit) {
    val accents = LocalAccents.current
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        DrillLaunchCard(
            title = "Hindi Grammar Mini-Quiz (व्याकरण)",
            subtitle = "10 exam-pattern MCQs covering संधि, समास, उपसर्ग, तत्सम-तद्भव, पर्यायवाची, विलोम, मुहावरे, अलंकार & शुद्ध वर्तनी with explanations.",
            accentSoft = accents.saffronSoft,
            accentInk = accents.saffronInk,
            buttonText = "Start Hindi Drill",
            tag = "start_hindi_grammar_quiz",
            onClick = { onStartGrammarQuiz("hindi") }
        )
        DrillLaunchCard(
            title = "English Grammar Mini-Quiz",
            subtitle = "10 high-yield MCQs on Subject-Verb Agreement, Articles, Conditionals, Prepositions, Tenses, Voice, Narration & Idioms.",
            accentSoft = accents.tealSoft,
            accentInk = accents.tealInk,
            buttonText = "Start English Drill",
            tag = "start_english_grammar_quiz",
            onClick = { onStartGrammarQuiz("english") }
        )
    }
}

@Composable
private fun DrillLaunchCard(
    title: String,
    subtitle: String,
    accentSoft: androidx.compose.ui.graphics.Color,
    accentInk: androidx.compose.ui.graphics.Color,
    buttonText: String,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(shape = RoundedCornerShape(10.dp), color = accentSoft) {
                Icon(
                    Icons.Rounded.Quiz,
                    contentDescription = null,
                    tint = accentInk,
                    modifier = Modifier.padding(8.dp).size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.testTag(tag)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(buttonText)
            }
        }
    }
}

@Composable
private fun ResultRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
    }
}
