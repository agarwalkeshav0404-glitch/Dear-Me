package com.dearme.app.feature.today

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TodayScreen(
    state: TodayUiState,
    onStart: () -> Unit,
    onPlan: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.padding(horizontal = 20.dp, vertical = 24.dp)) {
        Text("Today  /  Sample day", style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(8.dp))
        Text(
            state.name?.takeIf { it.isNotBlank() }?.let { "Hello, $it" } ?: "Hello",
            Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.height(24.dp))
        CurrentTask(state.currentTask, onStart, onPlan)
        Spacer(Modifier.height(28.dp))
        Text("Daily schedule", Modifier.semantics { heading() },
            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        if (state.schedule.isEmpty()) Text("Nothing scheduled today")
        state.schedule.forEachIndexed { index, entry ->
            if (index > 0) HorizontalDivider()
            ScheduleRow(entry)
        }
    }
}

@Composable
private fun CurrentTask(task: ScheduleEntry?, onStart: () -> Unit, onPlan: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(task?.let { "Current task  ·  ${it.time}" } ?: "Current task",
                style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(10.dp))
            Text(task?.title ?: "No task right now", style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = if (task != null) onStart else onPlan,
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
            ) { Text(if (task != null) "Start working" else "Open Plan") }
            if (task != null) {
                Spacer(Modifier.height(8.dp))
                Text("Preview only · Opens Focus without starting a timer.",
                    style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun ScheduleRow(entry: ScheduleEntry) {
    Row(
        Modifier.fillMaxWidth().semantics(mergeDescendants = true) {}.padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(entry.time, style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Surface(
            shape = CircleShape,
            color = if (entry.isCurrent) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outlineVariant,
            modifier = Modifier.size(8.dp)
        ) {}
        Column(Modifier.weight(1f)) {
            if (entry.isCurrent) Text("Current", style = MaterialTheme.typography.labelMedium)
            Text(entry.title, style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (entry.isCurrent) FontWeight.SemiBold else FontWeight.Normal)
        }
    }
}
