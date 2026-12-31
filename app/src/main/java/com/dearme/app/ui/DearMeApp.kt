package com.dearme.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.dearme.app.feature.today.TodayScreen
import com.dearme.app.feature.today.sampleToday

private enum class Destination { Today, Plan, Alarm, Focus, More }

@Composable
fun DearMeApp() {
    var selected by rememberSaveable { mutableStateOf(Destination.Today) }
    val todayScroll = rememberScrollState()
    BackHandler(enabled = selected != Destination.Today) { selected = Destination.Today }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                Destination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = selected == destination,
                        onClick = { selected = destination },
                        icon = { DestinationIcon(destination) },
                        label = { Text(destination.name) }
                    )
                }
            }
        }
    ) { padding ->
        Box(
            Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            val content = Modifier.widthIn(max = 640.dp).fillMaxWidth()
            if (selected == Destination.Today) {
                TodayScreen(
                    state = sampleToday,
                    onStart = { selected = Destination.Focus },
                    onPlan = { selected = Destination.Plan },
                    modifier = content.verticalScroll(todayScroll)
                )
            } else {
                Placeholder(selected, content.verticalScroll(rememberScrollState()))
            }
        }
    }
}

@Composable
private fun Placeholder(destination: Destination, modifier: Modifier) {
    Column(modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(destination.name, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineLarge)
        Text("Placeholder · ${destination.name} is not available yet.")
        if (destination == Destination.Focus) Text("No focus session has started.")
    }
}

// The adjacent tab label supplies the accessible name.
@Composable
private fun DestinationIcon(destination: Destination) {
    val color = LocalContentColor.current
    Canvas(Modifier.size(24.dp)) {
        val unit = size.width / 24
        val stroke = Stroke(1.8f * unit)
        fun point(x: Int, y: Int) = Offset(x * unit, y * unit)
        fun line(x: Int, y: Int, endX: Int, endY: Int) =
            drawLine(color, point(x, y), point(endX, endY), stroke.width, StrokeCap.Round)
        when (destination) {
            Destination.Today -> {
                drawCircle(color, 5 * unit, style = stroke)
                repeat(8) {
                    val angle = it * Math.PI / 4
                    val ray = Offset(kotlin.math.cos(angle).toFloat(), kotlin.math.sin(angle).toFloat())
                    drawLine(color, center + ray * (8 * unit), center + ray * (10 * unit),
                        stroke.width, StrokeCap.Round)
                }
            }
            Destination.Plan -> {
                drawRoundRect(color, point(3, 5), Size(18 * unit, 16 * unit),
                    CornerRadius(3 * unit), style = stroke)
                line(3, 10, 21, 10)
                line(8, 3, 8, 7)
                line(16, 3, 16, 7)
            }
            Destination.Alarm -> {
                drawCircle(color, 8 * unit, point(12, 13), style = stroke)
                line(12, 9, 12, 13)
                line(12, 13, 15, 15)
                line(3, 6, 6, 3)
                line(18, 3, 21, 6)
            }
            Destination.Focus -> {
                drawCircle(color, 9 * unit, style = stroke)
                drawCircle(color, 4 * unit, style = stroke)
            }
            Destination.More -> listOf(5, 12, 19).forEach { drawCircle(color, 2 * unit, point(it, 12)) }
        }
    }
}
