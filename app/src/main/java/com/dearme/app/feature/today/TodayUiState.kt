package com.dearme.app.feature.today

data class ScheduleEntry(val time: String, val title: String, val isCurrent: Boolean = false)

data class TodayUiState(val name: String?, val schedule: List<ScheduleEntry>) {
    val currentTask: ScheduleEntry? get() = schedule.firstOrNull { it.isCurrent }
}

// Fictional snapshot, independent of the device clock and the phone owner.
internal val sampleToday = TodayUiState(
    name = "Alex",
    schedule = listOf(
        ScheduleEntry("09:00", "Morning lecture"),
        ScheduleEntry("10:00", "Review lecture notes", isCurrent = true),
        ScheduleEntry("11:00", "Study group"),
        ScheduleEntry("12:00", "Lunch break"),
        ScheduleEntry("13:00", "Afternoon lab"),
        ScheduleEntry("15:00", "Travel home")
    )
)
