package com.dearme.app

import com.dearme.app.feature.today.ScheduleEntry
import com.dearme.app.feature.today.TodayUiState
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class TodayUiStateTest {
    @Test fun currentTaskComesFromTheMarkedScheduleEntry() {
        val task = ScheduleEntry("10:00", "Study", isCurrent = true)
        val state = TodayUiState(null, listOf(ScheduleEntry("09:00", "Class"), task))
        assertSame(task, state.currentTask)
    }

    @Test fun noImplicitStartForEmptyOrUpcomingSchedule() {
        assertNull(TodayUiState(null, emptyList()).currentTask)
        assertNull(TodayUiState(null, listOf(ScheduleEntry("14:00", "Lab"))).currentTask)
    }
}
