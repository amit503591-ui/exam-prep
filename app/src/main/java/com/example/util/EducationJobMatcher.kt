package com.example.util

import com.example.data.local.JobVacancyEntity

enum class EducationOption(val labelEn: String, val labelHi: String) {
    ALL("All Qualifications", "सभी योग्यताएं"),
    CLASS_8("8th Pass", "8वीं पास"),
    CLASS_10("10th Pass", "10वीं पास"),
    CLASS_12("12th Pass (10+2)", "12वीं पास (10+2)"),
    ITI_DIPLOMA("ITI / Diploma", "ITI / डिप्लोमा"),
    GRADUATE("Graduate (Any)", "स्नातक (कोई भी)"),
    TECH_CS("B.Tech / BE / BCA / CS", "बी.टेक / BCA / CS"),
    TEACHING("B.Ed / D.El.Ed / CTET", "B.Ed / D.El.Ed / CTET"),
    NURSING_MED("B.Sc Nursing / GNM", "नर्सिंग / GNM"),
    POST_GRAD("Post Graduate (PG)", "स्नातकोत्तर (PG)");

    fun label(isHindi: Boolean): String = if (isHindi) labelHi else labelEn
}

object EducationJobMatcher {

    /**
     * Checks whether a vacancy matches the user's selected education option.
     * School-level options match jobs open to that level or lower; specialized
     * tracks match both their specialized roles and general graduate roles.
     */
    fun matches(job: JobVacancyEntity, option: EducationOption): Boolean {
        if (option == EducationOption.ALL) return true
        val q = job.qualification.lowercase()
        val t = job.title.lowercase()

        val has8th = q.contains("8th")
        val has10th = q.contains("10th") || q.contains("matric")
        val has12th = q.contains("12th") || q.contains("10+2") || q.contains("intermediate")
        val hasItiDip = q.contains("iti") || q.contains("diploma")
        val hasTechCs = q.contains("b.tech") || q.contains("be/") || q.contains("/be") ||
            q.contains("bca") || q.contains("mca") || q.contains("pgdca") ||
            q.contains("b.sc(cs") || q.contains("b.sc(phy") || q.contains("computer") ||
            q.contains("rscit") || q.contains("engg") || t.contains("engineer") ||
            t.contains("computer instructor") || t.contains("psu")
        val hasTeaching = q.contains("b.ed") || q.contains("d.el.ed") || q.contains("ctet") ||
            q.contains("stet") || job.category.equals("Teaching", ignoreCase = true)
        val hasNursing = q.contains("nursing") || q.contains("gnm")
        val hasPg = q.contains("pg") || q.contains("m.sc") || q.contains("post grad")
        val hasAnyGrad = q.contains("graduat") || q.contains("bachelor") || q.contains("any discipline") ||
            q.contains("any stream") || q.contains("degree")

        return when (option) {
            EducationOption.ALL -> true
            EducationOption.CLASS_8 -> has8th
            EducationOption.CLASS_10 -> has8th || has10th
            EducationOption.CLASS_12 -> has8th || has10th || has12th
            EducationOption.ITI_DIPLOMA -> has10th || has12th || hasItiDip
            EducationOption.GRADUATE -> hasAnyGrad || has12th || has10th
            EducationOption.TECH_CS -> hasTechCs || (hasAnyGrad && !hasTeaching && !hasNursing)
            EducationOption.TEACHING -> hasTeaching
            EducationOption.NURSING_MED -> hasNursing
            EducationOption.POST_GRAD -> hasPg || hasAnyGrad || hasTeaching
        }
    }

    /**
     * Exact-target mode: returns only jobs explicitly mentioning that qualification
     * tier (useful when users want strictly "10th Pass" or strictly "B.Tech" jobs).
     */
    fun matchesStrictly(job: JobVacancyEntity, option: EducationOption): Boolean {
        if (option == EducationOption.ALL) return true
        val q = job.qualification.lowercase()
        val t = job.title.lowercase()
        return when (option) {
            EducationOption.ALL -> true
            EducationOption.CLASS_8 -> q.contains("8th")
            EducationOption.CLASS_10 -> q.contains("10th") || q.contains("matric")
            EducationOption.CLASS_12 -> q.contains("12th") || q.contains("10+2") || q.contains("intermediate")
            EducationOption.ITI_DIPLOMA -> q.contains("iti") || q.contains("diploma")
            EducationOption.GRADUATE -> q.contains("graduat") || q.contains("bachelor") || q.contains("degree")
            EducationOption.TECH_CS -> q.contains("b.tech") || q.contains("be/") || q.contains("/be") ||
                q.contains("bca") || q.contains("mca") || q.contains("pgdca") ||
                q.contains("cs/it") || q.contains("engg") || t.contains("computer instructor") ||
                t.contains("engineer") || t.contains("psu")
            EducationOption.TEACHING -> q.contains("b.ed") || q.contains("d.el.ed") || q.contains("ctet") ||
                q.contains("stet") || job.category.equals("Teaching", ignoreCase = true)
            EducationOption.NURSING_MED -> q.contains("nursing") || q.contains("gnm")
            EducationOption.POST_GRAD -> q.contains("pg") || q.contains("m.sc") || q.contains("post grad")
        }
    }

    fun countFor(vacancies: List<JobVacancyEntity>, option: EducationOption, strict: Boolean = false): Int =
        vacancies.count { if (strict) matchesStrictly(it, option) else matches(it, option) }
}
