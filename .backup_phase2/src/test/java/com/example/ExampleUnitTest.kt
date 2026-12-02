package com.example

import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationLevel
import com.example.data.model.GyaanContentType
import com.example.data.model.LearningLevel
import com.example.data.model.RewardDurationOption
import com.example.data.repository.SmartStudyCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun educationLevelsCoverClass6ToCollegeAndOther() {
        assertTrue(EducationLevel.entries.size >= 11)
        assertTrue(EducationLevel.entries.any { it == EducationLevel.CLASS_6 })
        assertTrue(EducationLevel.entries.any { it == EducationLevel.COLLEGE_UG })
    }

    @Test
    fun plannedFeaturesHaveExplicitHonestStatus() {
        assertEquals(10, SmartStudyCatalog.plannedFutureFeatures.size)
        val allowedStatuses = setOf("Planned", "Coming Soon", "Needs AI API", "Needs Backend")
        assertTrue(
            SmartStudyCatalog.plannedFutureFeatures.all { it.statusBadge in allowedStatuses }
        )
    }

    @Test
    fun demoNotesAreExplicitlyLabeledAsDemoContent() {
        assertTrue(SmartStudyCatalog.demoNotes.isNotEmpty())
        assertTrue(SmartStudyCatalog.demoNotes.all { it.isDemoContent })
    }

    @Test
    fun phase2CurriculumBoardsAndLevelsAreComplete() {
        assertEquals(listOf(CurriculumBoard.NCERT, CurriculumBoard.SCERT, CurriculumBoard.CBSE), CurriculumBoard.entries)
        assertEquals(4, LearningLevel.entries.size)
        assertEquals(listOf(1, 2, 3, 4), LearningLevel.entries.map { it.levelNumber })
        assertTrue(SmartStudyCatalog.curriculumFocusClasses.containsAll(
            listOf(EducationLevel.CLASS_7, EducationLevel.CLASS_8, EducationLevel.CLASS_9, EducationLevel.CLASS_10)
        ))
    }

    @Test
    fun gyaanNotesGeneratorSupportsAll10ContentTypes() {
        assertEquals(10, GyaanContentType.entries.size)
    }

    @Test
    fun chapterTestsAndPointsLevelsWorkConsistently() {
        val forceMcqs = SmartStudyCatalog.questionsForChapter("ch_sci_force")
        assertTrue(forceMcqs.size >= 3)
        assertTrue(forceMcqs.all { it.options.size == 4 })
        assertEquals(1, SmartStudyCatalog.levelForPoints(0).levelNumber)
        assertEquals(2, SmartStudyCatalog.levelForPoints(120).levelNumber)
        assertEquals(3, SmartStudyCatalog.levelForPoints(300).levelNumber)
        assertEquals(4, SmartStudyCatalog.levelForPoints(550).levelNumber)
    }

    @Test
    fun rewardDurationsSupport1h2h5h6h() {
        assertEquals(listOf(1, 2, 5, 6), RewardDurationOption.entries.map { it.hours })
    }
}
