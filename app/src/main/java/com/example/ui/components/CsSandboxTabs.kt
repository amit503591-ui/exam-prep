package com.example.ui.components

import android.database.sqlite.SQLiteDatabase
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalAccents
import java.util.Locale

private data class SqlResult(
    val columns: List<String> = emptyList(),
    val rows: List<List<String>> = emptyList(),
    val message: String = "",
    val isError: Boolean = false
)

private fun initSandboxDatabase(): SQLiteDatabase {
    val db = SQLiteDatabase.create(null)
    db.execSQL("CREATE TABLE DEPT (DEPTNO INT PRIMARY KEY, DNAME TEXT, LOC TEXT)")
    db.execSQL("INSERT INTO DEPT VALUES (10, 'CS', 'JAIPUR'), (20, 'ECE', 'DELHI'), (30, 'MECH', 'KOTA'), (40, 'HR', 'MUMBAI')")
    db.execSQL("CREATE TABLE EMP (EMPNO INT PRIMARY KEY, ENAME TEXT, JOB TEXT, SAL INT, DEPTNO INT)")
    db.execSQL(
        "INSERT INTO EMP VALUES " +
            "(101, 'ARUN', 'CLERK', 28000, 10), " +
            "(102, 'PRIYA', 'ANALYST', 55000, 10), " +
            "(103, 'ROHAN', 'MANAGER', 72000, 20), " +
            "(104, 'NEHA', 'ENGINEER', 48000, 20), " +
            "(105, 'VIKRAM', 'CLERK', 26000, 30), " +
            "(106, 'ANITA', 'MANAGER', 81000, 10)"
    )
    db.execSQL("CREATE TABLE STUDENT (ROLL INT PRIMARY KEY, NAME TEXT, BRANCH TEXT)")
    db.execSQL("INSERT INTO STUDENT VALUES (1, 'AARAV', 'CS'), (2, 'DIYA', 'IT'), (3, 'KABIR', 'CS'), (4, 'MEERA', 'ECE')")
    db.execSQL("CREATE TABLE MARKS (ROLL INT, SUBJECT TEXT, SCORE INT)")
    db.execSQL(
        "INSERT INTO MARKS VALUES " +
            "(1, 'DBMS', 88), (1, 'OS', 92), " +
            "(2, 'DBMS', 79), (2, 'OS', 85), " +
            "(3, 'DBMS', 95), (3, 'OS', 74), " +
            "(4, 'DBMS', 68), (4, 'OS', 71)"
    )
    return db
}

@Composable
fun SqlSandboxTab() {
    val accents = LocalAccents.current
    val db = remember { initSandboxDatabase() }
    DisposableEffect(db) { onDispose { db.close() } }

    var query by remember { mutableStateOf("SELECT E.ENAME, E.JOB, E.SAL, D.DNAME FROM EMP E JOIN DEPT D ON E.DEPTNO = D.DEPTNO WHERE E.SAL >= 45000 ORDER BY E.SAL DESC;") }
    var result by remember { mutableStateOf<SqlResult?>(null) }

    val presets = listOf(
        "JOIN" to "SELECT E.ENAME, E.SAL, D.DNAME FROM EMP E INNER JOIN DEPT D ON E.DEPTNO = D.DEPTNO;",
        "GROUP BY" to "SELECT DEPTNO, COUNT(*) AS CNT, AVG(SAL) AS AVG_SAL FROM EMP GROUP BY DEPTNO HAVING COUNT(*) >= 1;",
        "2nd Max" to "SELECT MAX(SAL) AS SECOND_HIGHEST FROM EMP WHERE SAL < (SELECT MAX(SAL) FROM EMP);",
        "Subquery" to "SELECT NAME FROM STUDENT WHERE ROLL IN (SELECT ROLL FROM MARKS WHERE SCORE >= 90);",
        "LEFT JOIN" to "SELECT D.DNAME, E.ENAME FROM DEPT D LEFT JOIN EMP E ON D.DEPTNO = E.DEPTNO;"
    )

    fun runQuery(sql: String) {
        val trimmed = sql.trim()
        if (trimmed.isEmpty()) return
        val upper = trimmed.uppercase(Locale.US)
        if (upper.contains("ATTACH") || upper.contains("DETACH") || upper.contains("PRAGMA")) {
            result = SqlResult(message = "Blocked in sandbox: ATTACH, DETACH, and PRAGMA are disabled for safety.", isError = true)
            return
        }
        result = try {
            val isSelect = upper.startsWith("SELECT") || upper.startsWith("WITH") || upper.startsWith("EXPLAIN")
            if (isSelect) {
                db.rawQuery(trimmed, null).use { cursor ->
                    val cols = cursor.columnNames.toList()
                    val rows = mutableListOf<List<String>>()
                    var limit = 0
                    while (cursor.moveToNext() && limit < 50) {
                        rows.add(List(cols.size) { c -> cursor.getString(c) ?: "NULL" })
                        limit++
                    }
                    SqlResult(columns = cols, rows = rows, message = "${rows.size} row(s) returned")
                }
            } else {
                db.execSQL(trimmed)
                SqlResult(message = "Statement executed in in-memory sandbox.")
            }
        } catch (e: Exception) {
            SqlResult(message = "SQL Error: ${e.localizedMessage ?: "invalid syntax"}", isError = true)
        }
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Offline SQL Practice Lab", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "Tables: EMP, DEPT, STUDENT, MARKS (isolated RAM DB)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = {
                    val fresh = initSandboxDatabase()
                    fresh.close()
                    query = presets.first().second
                    result = SqlResult(message = "Sample query loaded. Tap Run Query.")
                }) {
                    Icon(Icons.Rounded.Refresh, contentDescription = "Reset sample query")
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(presets) { (label, sql) ->
                    FilterChip(
                        selected = query == sql,
                        onClick = { query = sql; runQuery(sql) },
                        label = { Text(label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accents.tealSoft,
                            selectedLabelColor = accents.tealInk
                        )
                    )
                }
            }

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("SQL Query") },
                minLines = 3,
                maxLines = 6,
                textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                modifier = Modifier.fillMaxWidth().testTag("sql_sandbox_input")
            )

            Button(
                onClick = { runQuery(query) },
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("sql_sandbox_run_button")
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Run Query")
            }

            result?.let { res ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (res.isError) accents.saffronSoft else accents.tealSoft,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            res.message,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (res.isError) accents.saffronInk else accents.tealInk
                        )
                        if (res.columns.isNotEmpty()) {
                            Column(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                                Row(modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer)) {
                                    res.columns.forEach { col ->
                                        Text(
                                            text = col,
                                            fontFamily = FontFamily.Monospace,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.width(104.dp).padding(horizontal = 6.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                                res.rows.forEachIndexed { rIdx, row ->
                                    Row(
                                        modifier = Modifier.background(
                                            if (rIdx % 2 == 0) MaterialTheme.colorScheme.surfaceContainerLowest
                                            else MaterialTheme.colorScheme.surfaceContainer
                                        )
                                    ) {
                                        row.forEach { cell ->
                                            Text(
                                                text = cell,
                                                fontFamily = FontFamily.Monospace,
                                                style = MaterialTheme.typography.labelSmall,
                                                modifier = Modifier.width(104.dp).padding(horizontal = 6.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private data class SimProcess(val pid: String, val arrival: Int, val burst: Int)
private data class GanttSlice(val pid: String, val start: Int, val end: Int)
private data class ProcessMetric(val pid: String, val at: Int, val bt: Int, val ct: Int, val tat: Int, val wt: Int)

private fun simulateCpu(algo: String, processes: List<SimProcess>, quantum: Int): Pair<List<GanttSlice>, List<ProcessMetric>> {
    if (processes.isEmpty()) return emptyList<GanttSlice>() to emptyList()
    val sorted = processes.sortedBy { it.arrival }
    val slices = mutableListOf<GanttSlice>()
    val ctMap = mutableMapOf<String, Int>()

    when (algo) {
        "FCFS" -> {
            var t = 0
            sorted.forEach { p ->
                if (t < p.arrival) {
                    slices.add(GanttSlice("IDLE", t, p.arrival))
                    t = p.arrival
                }
                slices.add(GanttSlice(p.pid, t, t + p.burst))
                t += p.burst
                ctMap[p.pid] = t
            }
        }
        "SJF" -> {
            val pending = sorted.toMutableList()
            var t = 0
            while (pending.isNotEmpty()) {
                val avail = pending.filter { it.arrival <= t }
                if (avail.isEmpty()) {
                    val nextAt = pending.minOf { it.arrival }
                    slices.add(GanttSlice("IDLE", t, nextAt))
                    t = nextAt
                    continue
                }
                val pick = avail.minWith(compareBy({ it.burst }, { it.arrival }))
                pending.remove(pick)
                slices.add(GanttSlice(pick.pid, t, t + pick.burst))
                t += pick.burst
                ctMap[pick.pid] = t
            }
        }
        "SRTF" -> {
            val rem = sorted.associate { it.pid to it.burst }.toMutableMap()
            var t = 0
            var completed = 0
            while (completed < sorted.size && t < 500) {
                val avail = sorted.filter { it.arrival <= t && (rem[it.pid] ?: 0) > 0 }
                if (avail.isEmpty()) {
                    val last = slices.lastOrNull()
                    if (last != null && last.pid == "IDLE") slices[slices.lastIndex] = last.copy(end = t + 1)
                    else slices.add(GanttSlice("IDLE", t, t + 1))
                    t++
                    continue
                }
                val pick = avail.minWith(compareBy({ rem[it.pid] ?: 0 }, { it.arrival }))
                val last = slices.lastOrNull()
                if (last != null && last.pid == pick.pid) slices[slices.lastIndex] = last.copy(end = t + 1)
                else slices.add(GanttSlice(pick.pid, t, t + 1))
                val nextRem = (rem[pick.pid] ?: 1) - 1
                rem[pick.pid] = nextRem
                t++
                if (nextRem == 0) {
                    ctMap[pick.pid] = t
                    completed++
                }
            }
        }
        else -> { // Round Robin
            val q = quantum.coerceAtLeast(1)
            val rem = sorted.associate { it.pid to it.burst }.toMutableMap()
            val queue = ArrayDeque<SimProcess>()
            var idx = 0
            var t = 0
            while (idx < sorted.size && sorted[idx].arrival <= t) {
                queue.addLast(sorted[idx++])
            }
            while (ctMap.size < sorted.size && t < 600) {
                if (queue.isEmpty()) {
                    val nextAt = sorted[idx].arrival
                    slices.add(GanttSlice("IDLE", t, nextAt))
                    t = nextAt
                    while (idx < sorted.size && sorted[idx].arrival <= t) {
                        queue.addLast(sorted[idx++])
                    }
                    continue
                }
                val p = queue.removeFirst()
                val run = minOf(q, rem[p.pid] ?: 0)
                slices.add(GanttSlice(p.pid, t, t + run))
                t += run
                rem[p.pid] = (rem[p.pid] ?: 0) - run
                while (idx < sorted.size && sorted[idx].arrival <= t) {
                    queue.addLast(sorted[idx++])
                }
                if ((rem[p.pid] ?: 0) > 0) queue.addLast(p)
                else ctMap[p.pid] = t
            }
        }
    }

    val metrics = sorted.map { p ->
        val ct = ctMap[p.pid] ?: 0
        val tat = (ct - p.arrival).coerceAtLeast(0)
        val wt = (tat - p.burst).coerceAtLeast(0)
        ProcessMetric(p.pid, p.arrival, p.burst, ct, tat, wt)
    }
    return slices to metrics
}

@Composable
fun CpuSchedulerTab() {
    val accents = LocalAccents.current
    val algos = listOf("FCFS", "SJF", "SRTF", "Round Robin")
    var selectedAlgo by remember { mutableStateOf("Round Robin") }
    var quantum by remember { mutableIntStateOf(2) }
    val processes = remember {
        mutableStateListOf(
            SimProcess("P1", 0, 5),
            SimProcess("P2", 1, 3),
            SimProcess("P3", 2, 6),
            SimProcess("P4", 4, 2)
        )
    }
    var newAt by remember { mutableStateOf("0") }
    var newBt by remember { mutableStateOf("4") }

    val (slices, metrics) = remember(selectedAlgo, quantum, processes.toList()) {
        simulateCpu(selectedAlgo, processes.toList(), quantum)
    }
    val avgTat = if (metrics.isNotEmpty()) metrics.map { it.tat }.average() else 0.0
    val avgWt = if (metrics.isNotEmpty()) metrics.map { it.wt }.average() else 0.0
    val palette = listOf(accents.teal, accents.saffron, MaterialTheme.colorScheme.primary, accents.gold, Color(0xFF6A5ACD))

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("OS CPU Scheduling Simulator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(algos) { algo ->
                    FilterChip(
                        selected = selectedAlgo == algo,
                        onClick = { selectedAlgo = algo },
                        label = { Text(algo) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accents.saffronSoft,
                            selectedLabelColor = accents.saffronInk
                        )
                    )
                }
            }

            if (selectedAlgo == "Round Robin") {
                Column {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Time Quantum", style = MaterialTheme.typography.labelLarge)
                        Text("$quantum ms", fontWeight = FontWeight.Bold, color = accents.saffronInk)
                    }
                    Slider(value = quantum.toFloat(), onValueChange = { quantum = it.toInt() }, valueRange = 1f..8f, steps = 6)
                }
            }

            // Gantt Chart
            Text("Gantt Chart", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                slices.forEach { s ->
                    val dur = (s.end - s.start).coerceAtLeast(1)
                    val pIdx = s.pid.removePrefix("P").toIntOrNull()?.minus(1) ?: 0
                    val bg = if (s.pid == "IDLE") MaterialTheme.colorScheme.surfaceContainer else palette[pIdx % palette.size]
                    Column(horizontalAlignment = Alignment.Start) {
                        Box(
                            modifier = Modifier
                                .width((dur * 26).coerceAtLeast(36).dp)
                                .height(36.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(bg),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = s.pid,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (s.pid == "IDLE") MaterialTheme.colorScheme.onSurfaceVariant else Color.White
                            )
                        }
                        Text("${s.start}–${s.end}", style = MaterialTheme.typography.labelSmall, fontFamily = FontFamily.Monospace)
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Metrics Table
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("PID", "AT", "BT", "CT", "TAT", "WT").forEach { h ->
                    Text(h, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                }
            }
            metrics.forEach { m ->
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(m.pid, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("${m.at}", style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace, modifier = Modifier.weight(1f))
                    Text("${m.bt}", style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace, modifier = Modifier.weight(1f))
                    Text("${m.ct}", style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace, modifier = Modifier.weight(1f))
                    Text("${m.tat}", style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace, modifier = Modifier.weight(1f))
                    Text("${m.wt}", style = MaterialTheme.typography.labelMedium, fontFamily = FontFamily.Monospace, modifier = Modifier.weight(1f))
                }
            }

            Surface(shape = RoundedCornerShape(12.dp), color = accents.tealSoft, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Avg Turnaround", style = MaterialTheme.typography.labelSmall, color = accents.tealInk)
                        Text(String.format(Locale.US, "%.2f", avgTat), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = accents.tealInk)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Avg Waiting", style = MaterialTheme.typography.labelSmall, color = accents.tealInk)
                        Text(String.format(Locale.US, "%.2f", avgWt), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = accents.tealInk)
                    }
                }
            }

            // Process list editor
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = newAt,
                    onValueChange = { newAt = it.filter(Char::isDigit).take(2) },
                    label = { Text("AT") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = newBt,
                    onValueChange = { newBt = it.filter(Char::isDigit).take(2) },
                    label = { Text("BT") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                OutlinedButton(
                    onClick = {
                        val at = newAt.toIntOrNull() ?: 0
                        val bt = (newBt.toIntOrNull() ?: 1).coerceIn(1, 20)
                        val nextNum = processes.size + 1
                        if (processes.size < 8) {
                            processes.add(SimProcess("P$nextNum", at, bt))
                        }
                    },
                    modifier = Modifier.height(52.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = "Add process")
                    Text("Add")
                }
                if (processes.size > 2) {
                    IconButton(onClick = { processes.removeAt(processes.lastIndex) }) {
                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove last process")
                    }
                }
            }
        }
    }
}
