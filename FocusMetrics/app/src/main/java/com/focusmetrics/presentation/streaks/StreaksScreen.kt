package com.focusmetrics.presentation.streaks

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.focusmetrics.R
import com.focusmetrics.ads.BannerAdView
import com.focusmetrics.domain.model.HeatmapDay
import com.focusmetrics.presentation.theme.HeatHigh
import com.focusmetrics.presentation.theme.HeatLow
import com.focusmetrics.presentation.theme.HeatMax
import com.focusmetrics.presentation.theme.HeatMid
import com.focusmetrics.presentation.theme.HeatNone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreaksScreen(viewModel: StreaksViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.streaks_title)) }) },
        bottomBar = { BannerAdView(modifier = Modifier.fillMaxWidth()) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            // Streak counter
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.LocalFireDepartment,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "${uiState.currentStreak}",
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = stringResource(R.string.streaks_current_streak) +
                                    " · Best: ${uiState.longestStreak} ${stringResource(R.string.streaks_days)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Today's goal
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            stringResource(R.string.streaks_todays_goal),
                            style = MaterialTheme.typography.titleMedium
                        )
                        IconButton(onClick = { viewModel.showGoalDialog() }) {
                            Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.streaks_edit_goal))
                        }
                    }
                    val goal = uiState.todayGoal
                    if (goal != null) {
                        Text(
                            "${goal.achievedMinutes} / ${goal.targetMinutes} ${stringResource(R.string.streaks_minutes_focused)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { goal.progressFraction },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(MaterialTheme.shapes.small),
                            color = if (goal.isAchieved) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Weekly heatmap
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        stringResource(R.string.streaks_weekly_overview),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(12.dp))
                    WeeklyHeatmap(days = uiState.weekHeatmap)
                }
            }
        }
    }

    if (uiState.showGoalDialog) {
        GoalEditDialog(
            currentTarget = uiState.todayGoal?.targetMinutes ?: 60,
            onDismiss = { viewModel.dismissGoalDialog() },
            onSave = { viewModel.saveGoal(it) }
        )
    }
}

@Composable
private fun WeeklyHeatmap(days: List<HeatmapDay>) {
    val dayLabels = listOf("S", "M", "T", "W", "T", "F", "S")
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // Pad to 7 days
        val paddedDays = if (days.size < 7) {
            val padding = List(7 - days.size) { HeatmapDay("", 0, 0) }
            padding + days
        } else days.takeLast(7)

        paddedDays.forEachIndexed { index, day ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                val color = when (day.intensity) {
                    0 -> HeatNone
                    1 -> HeatLow
                    2 -> HeatMid
                    3 -> HeatHigh
                    else -> HeatMax
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(color)
                )
                Spacer(Modifier.height(4.dp))
                Text(dayLabels[index], style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Composable
private fun GoalEditDialog(
    currentTarget: Int,
    onDismiss: () -> Unit,
    onSave: (Int) -> Unit
) {
    var input by remember { mutableStateOf(currentTarget.toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.streaks_edit_goal)) },
        text = {
            OutlinedTextField(
                value = input,
                onValueChange = { if (it.all { c -> c.isDigit() }) input = it },
                label = { Text(stringResource(R.string.streaks_goal_minutes)) },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(onClick = { onSave(input.toIntOrNull() ?: currentTarget) }) {
                Text(stringResource(R.string.streaks_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.streaks_cancel)) }
        }
    )
}
