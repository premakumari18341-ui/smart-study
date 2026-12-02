package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.EducationLevel
import com.example.data.repository.SmartStudyCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Smart Study`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Smart Study", appName)
    }

    @Test
    fun `education levels cover class 6 to college and planned features are marked`() {
        assertTrue(EducationLevel.entries.size >= 10)
        assertTrue(SmartStudyCatalog.plannedFutureFeatures.size == 10)
        assertTrue(SmartStudyCatalog.plannedFutureFeatures.all {
            it.statusBadge == "Planned" || it.statusBadge == "Coming Soon"
        })
    }
}
