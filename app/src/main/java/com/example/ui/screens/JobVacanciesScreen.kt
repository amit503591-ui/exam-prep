package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.ExamGuideBlueprints
import com.example.data.local.JobVacancyEntity
import com.example.ui.theme.LocalAccents
import com.example.util.EducationJobMatcher
import com.example.util.EducationOption
import com.example.util.LocalAppStrings
import com.example.util.translateLabel

private val jobStatusFilters = listOf("All", "Closing Soon", "Active", "Upcoming", "Result Out")
private val jobCategoryFilters = listOf(
    "All", "UPSC", "SSC", "Railways", "Banking", "Rajasthan / RPSC", "Defence", "State PSC", "Teaching"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobVacanciesScreen(
    vacancies: List<JobVacancyEntity>,
    onToggleBookmark: (JobVacancyEntity) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current

    var query by remember { mutableStateOf("") }
    var selectedStatus by remember { mutableStateOf("All") }
    var selectedCategory by remember { mutableStateOf("All") }
    var selectedEducation by remember { mutableStateOf(EducationOption.ALL) }
    var strictEduMatch by remember { mutableStateOf(false) }
    var eduDropdownExpanded by remember { mutableStateOf(false) }
    var savedOnly by remember { mutableStateOf(false) }

    val filtered = remember(vacancies, query, selectedStatus, selectedCategory, selectedEducation, strictEduMatch, savedOnly) {
        val q = query.trim()
        vacancies.filter { item ->
            val matchStatus = selectedStatus == "All" || item.status == selectedStatus
            val matchCat = selectedCategory == "All" || item.category == selectedCategory
            val matchEdu = if (strictEduMatch) {
                EducationJobMatcher.matchesStrictly(item, selectedEducation)
            } else {
                EducationJobMatcher.matches(item, selectedEducation)
            }
            val matchSaved = !savedOnly || item.isBookmarked
            val matchQuery = q.isEmpty() ||
                item.title.contains(q, ignoreCase = true) ||
                item.organization.contains(q, ignoreCase = true) ||
                item.qualification.contains(q, ignoreCase = true) ||
                item.category.contains(q, ignoreCase = true)
            matchStatus && matchCat && matchEdu && matchSaved && matchQuery
        }
    }

    val activeCount = remember(vacancies) {
        vacancies.count { it.status == "Active" || it.status == "Closing Soon" }
    }

    fun openSafeHttps(url: String) {
        if (!url.startsWith("https://")) return
        runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    fun shareVacancy(job: JobVacancyEntity) {
        val bp = ExamGuideBlueprints.forJob(job)
        val text = buildString {
            appendLine(job.title)
            appendLine("${job.organization} · ${job.vacanciesCount}")
            appendLine("${strings.formStartDate}: ${job.formStartDate} | ${strings.formLastDate}: ${job.formLastDate}")
            appendLine("${strings.examDate}: ${job.examDate}")
            appendLine("${strings.examModeLabel}: ${if (strings.isHindi) bp.modeHi else bp.modeEn}")
            appendLine("${strings.examPatternLabel}: ${if (strings.isHindi) bp.examPatternHi else bp.examPatternEn}")
            appendLine("${strings.markingPatternLabel}: ${if (strings.isHindi) bp.markingPatternHi else bp.markingPatternEn}")
            appendLine("${strings.qualificationLabel}: ${if (strings.isHindi) bp.qualificationDetailHi else bp.qualificationDetailEn}")
            appendLine("${strings.ageRelaxationLabel}: ${if (strings.isHindi) bp.ageRelaxationHi else bp.ageRelaxationEn}")
            appendLine("${strings.postWiseSalaryLabel}:")
            bp.postSalaries.forEach {
                appendLine(" • ${if (strings.isHindi) it.postHi else it.postEn} (${it.level}): ${it.basicPay} · ${it.inHandApprox}")
            }
            if (job.applyUrl.startsWith("https://")) appendLine("${strings.btnApplyOnline}: ${job.applyUrl}")
            else if (job.notificationUrl.startsWith("https://")) appendLine("${strings.btnNotification}: ${job.notificationUrl}")
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        runCatching {
            context.startActivity(Intent.createChooser(intent, strings.share))
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = strings.jobsTitle,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "$activeCount ${strings.activeJobsLabel} · ${vacancies.size} ${strings.itemsLabel}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            navigationIcon = {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("jobs_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = strings.back
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "jobs_search_and_disclaimer") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("jobs_search_input"),
                        placeholder = { Text(strings.jobsSearchHint) },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = strings.search) },
                        trailingIcon = {
                            if (query.isNotEmpty()) {
                                IconButton(onClick = { query = "" }) {
                                    Icon(Icons.Rounded.Clear, contentDescription = strings.clear)
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )

                    // Find Job by Education Qualification selector
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.School,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = if (strings.isHindi) "शिक्षा के अनुसार नौकरी खोजें" else "Find Job by Education",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "${filtered.size} ${if (strings.isHindi) "मिलीं" else "found"}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            ExposedDropdownMenuBox(
                                expanded = eduDropdownExpanded,
                                onExpandedChange = { eduDropdownExpanded = !eduDropdownExpanded },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                OutlinedTextField(
                                    value = selectedEducation.label(strings.isHindi),
                                    onValueChange = {},
                                    readOnly = true,
                                    singleLine = true,
                                    label = {
                                        Text(if (strings.isHindi) "अपनी योग्यता चुनें" else "Select Your Qualification")
                                    },
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = eduDropdownExpanded)
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                        .fillMaxWidth()
                                        .testTag("jobs_education_dropdown")
                                )
                                DropdownMenu(
                                    expanded = eduDropdownExpanded,
                                    onDismissRequest = { eduDropdownExpanded = false }
                                ) {
                                    EducationOption.entries.forEach { option ->
                                        val count = EducationJobMatcher.countFor(vacancies, option, strictEduMatch)
                                        DropdownMenuItem(
                                            text = {
                                                Text("${option.label(strings.isHindi)} ($count)")
                                            },
                                            onClick = {
                                                selectedEducation = option
                                                eduDropdownExpanded = false
                                            },
                                            modifier = Modifier.testTag("jobs_edu_opt_${option.name.lowercase()}")
                                        )
                                    }
                                }
                            }

                            if (selectedEducation != EducationOption.ALL) {
                                Row(
                                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilterChip(
                                        selected = !strictEduMatch,
                                        onClick = { strictEduMatch = false },
                                        label = {
                                            Text(if (strings.isHindi) "सभी योग्य पद" else "All eligible jobs")
                                        },
                                        modifier = Modifier.testTag("jobs_edu_mode_eligible")
                                    )
                                    FilterChip(
                                        selected = strictEduMatch,
                                        onClick = { strictEduMatch = true },
                                        label = {
                                            Text(if (strings.isHindi) "केवल यही स्तर" else "Exact level only")
                                        },
                                        modifier = Modifier.testTag("jobs_edu_mode_strict")
                                    )
                                    FilterChip(
                                        selected = false,
                                        onClick = { selectedEducation = EducationOption.ALL },
                                        label = {
                                            Text(if (strings.isHindi) "रीसेट" else "Clear")
                                        },
                                        leadingIcon = {
                                            Icon(Icons.Rounded.Clear, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                EducationOption.entries.filter { it != EducationOption.ALL }.forEach { option ->
                                    FilterChip(
                                        selected = selectedEducation == option,
                                        onClick = {
                                            selectedEducation = if (selectedEducation == option) EducationOption.ALL else option
                                        },
                                        label = { Text(option.label(strings.isHindi)) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier.testTag("jobs_edu_chip_${option.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilterChip(
                            selected = savedOnly,
                            onClick = { savedOnly = !savedOnly },
                            label = { Text(strings.jobsBookmarkedOnly) },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (savedOnly) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = strings.jobsBookmarkedOnly,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = accents.saffronSoft,
                                selectedLabelColor = accents.saffronInk
                            ),
                            modifier = Modifier.testTag("jobs_saved_filter")
                        )
                        jobStatusFilters.forEach { st ->
                            val selected = selectedStatus == st
                            FilterChip(
                                selected = selected,
                                onClick = { selectedStatus = st },
                                label = { Text(strings.translateLabel(st)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("jobs_status_${st.lowercase().replace(' ', '_')}")
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        jobCategoryFilters.forEach { cat ->
                            val selected = selectedCategory == cat
                            FilterChip(
                                selected = selected,
                                onClick = { selectedCategory = cat },
                                label = { Text(strings.translateLabel(cat)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = accents.saffronSoft,
                                    selectedLabelColor = accents.saffronInk
                                ),
                                modifier = Modifier.testTag("jobs_cat_${cat.lowercase().replace(' ', '_').replace('/', '_')}")
                            )
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VerifiedUser,
                                contentDescription = null,
                                tint = accents.teal,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = strings.jobsDisclaimer,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (filtered.isEmpty()) {
                item(key = "jobs_empty") {
                    Surface(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WorkOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(32.dp)
                            )
                            Text(
                                text = strings.noJobsFound,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            } else {
                items(items = filtered, key = { it.id }) { job ->
                    JobVacancyCard(
                        job = job,
                        onToggleBookmark = { onToggleBookmark(job) },
                        onShare = { shareVacancy(job) },
                        onOpenUrl = ::openSafeHttps
                    )
                }
            }

            item(key = "jobs_bottom_spacer") {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun JobVacancyCard(
    job: JobVacancyEntity,
    onToggleBookmark: () -> Unit,
    onShare: () -> Unit,
    onOpenUrl: (String) -> Unit
) {
    val accents = LocalAccents.current
    val strings = LocalAppStrings.current
    val blueprint = remember(job.id) { ExamGuideBlueprints.forJob(job) }
    var expanded by remember(job.id) { mutableStateOf(false) }

    val (badgeBg, badgeFg) = when (job.status) {
        "Closing Soon" -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
        "Active" -> accents.tealSoft to accents.tealInk
        "Result Out" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        else -> accents.goldSoft to accents.gold
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("job_card_${job.id}"),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header badges + actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(color = badgeBg, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = strings.translateLabel(job.status),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = badgeFg,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = strings.translateLabel(job.category),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onShare) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = strings.share,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("job_bookmark_${job.id}")
                    ) {
                        Icon(
                            imageVector = if (job.isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = strings.save,
                            tint = if (job.isBookmarked) accents.saffronInk else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            // Title & org
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = job.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${job.organization} · ${strings.postsLabel}: ${job.vacanciesCount}",
                    style = MaterialTheme.typography.bodySmall,
                    color = accents.saffronInk,
                    fontWeight = FontWeight.Medium
                )
            }

            // Dates strip
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    DateMiniBlock(strings.formStartDate, job.formStartDate, Modifier.weight(1f))
                    DateMiniBlock(strings.formLastDate, job.formLastDate, Modifier.weight(1f))
                    DateMiniBlock(strings.examDate, job.examDate, Modifier.weight(1f))
                }
            }

            // Structured details
            JobDetailLine(Icons.Rounded.Computer, strings.examModeLabel, if (strings.isHindi) blueprint.modeHi else blueprint.modeEn)
            JobDetailLine(Icons.Rounded.School, strings.qualificationLabel, job.qualification)
            JobDetailLine(Icons.Rounded.Person, strings.ageLimitLabel, job.ageLimit)
            JobDetailLine(Icons.Rounded.Payments, strings.appFeeLabel, job.applicationFee)
            JobDetailLine(Icons.Rounded.Badge, strings.salaryLabel, job.salaryScale)
            JobDetailLine(Icons.Rounded.CalendarMonth, strings.selectionProcessLabel, job.selectionProcess)

            // Expand / Collapse Full Exam Guide (Syllabus, Pattern, Marking, Age Relaxation & Post-Wise Salary)
            OutlinedButton(
                onClick = { expanded = !expanded },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("job_guide_toggle_${job.id}")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                    contentDescription = null,
                    tint = accents.teal,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (expanded) strings.hideFullGuideLabel else strings.viewFullGuideLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = accents.tealInk,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) strings.hideFullGuideLabel else strings.viewFullGuideLabel,
                    tint = accents.tealInk
                )
            }

            AnimatedVisibility(visible = expanded) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BlueprintSection(
                            icon = Icons.Rounded.Quiz,
                            title = strings.examPatternLabel,
                            body = if (strings.isHindi) blueprint.examPatternHi else blueprint.examPatternEn,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        BlueprintSection(
                            icon = Icons.Rounded.FactCheck,
                            title = strings.markingPatternLabel,
                            body = if (strings.isHindi) blueprint.markingPatternHi else blueprint.markingPatternEn,
                            tint = accents.saffronInk
                        )
                        BlueprintSection(
                            icon = Icons.Rounded.Computer,
                            title = "${strings.examModeLabel} · ${strings.examMediumLabel}",
                            body = if (strings.isHindi) "${blueprint.modeHi}\n${strings.examMediumLabel}: ${blueprint.examMediumHi}"
                            else "${blueprint.modeEn}\n${strings.examMediumLabel}: ${blueprint.examMediumEn}",
                            tint = accents.tealInk
                        )
                        BlueprintSection(
                            icon = Icons.Rounded.School,
                            title = strings.qualificationLabel,
                            body = if (strings.isHindi) blueprint.qualificationDetailHi else blueprint.qualificationDetailEn,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        BlueprintSection(
                            icon = Icons.Rounded.Person,
                            title = strings.ageRelaxationLabel,
                            body = if (strings.isHindi) blueprint.ageRelaxationHi else blueprint.ageRelaxationEn,
                            tint = accents.saffronInk
                        )

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        // Detailed Syllabus Bullets
                        Text(
                            text = strings.syllabusLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        val sylList = if (strings.isHindi) blueprint.syllabusHi else blueprint.syllabusEn
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            sylList.forEach { bullet ->
                                Text(
                                    text = "• $bullet",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        // Post-Wise Expected Salary Matrix
                        Text(
                            text = strings.postWiseSalaryLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            blueprint.postSalaries.forEach { row ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                            Text(
                                                text = if (strings.isHindi) row.postHi else row.postEn,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "${row.level} · Basic: ${row.basicPay}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Text(
                                            text = row.inHandApprox,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = accents.tealInk
                                        )
                                    }
                                }
                            }
                        }
                        Text(
                            text = if (strings.isHindi) blueprint.noteHi else blueprint.noteEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Official links row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (job.applyUrl.startsWith("https://")) {
                    Button(
                        onClick = { onOpenUrl(job.applyUrl) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                        modifier = Modifier.testTag("job_apply_${job.id}")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(strings.btnApplyOnline, style = MaterialTheme.typography.labelLarge)
                    }
                }
                if (job.notificationUrl.startsWith("https://")) {
                    OutlinedButton(
                        onClick = { onOpenUrl(job.notificationUrl) },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        modifier = Modifier.testTag("job_notif_${job.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Description,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(strings.btnNotification, style = MaterialTheme.typography.labelLarge)
                    }
                }
                if (job.admitCardUrl.startsWith("https://")) {
                    OutlinedButton(
                        onClick = { onOpenUrl(job.admitCardUrl) },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Badge,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(strings.btnAdmitCard, style = MaterialTheme.typography.labelLarge)
                    }
                }
                if (job.resultUrl.startsWith("https://")) {
                    OutlinedButton(
                        onClick = { onOpenUrl(job.resultUrl) },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(strings.btnResult, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
private fun DateMiniBlock(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(end = 4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun JobDetailLine(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(16.dp)
        )
        Text(
            text = "$label: $value",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun BlueprintSection(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    body: String,
    tint: androidx.compose.ui.graphics.Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = tint,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = tint
            )
        }
        Text(
            text = body,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

