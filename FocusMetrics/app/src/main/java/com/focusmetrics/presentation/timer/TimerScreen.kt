package com.focusmetrics.presentation.timer

import android.app.Activity
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.focusmetrics.R
import com.focusmetrics.ads.BannerAdView
import com.focusmetrics.domain.model.TimerPhase
import com.focusmetrics.presentation.settings.AddCategoryDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    viewModel: TimerViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val timerState by viewModel.timerState.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    var showAddCategory by remember { mutableStateOf(false) }

    // Show interstitial when break starts
    LaunchedEffect(timerState.phase) {
        if (timerState.phase == TimerPhase.BREAK_RUNNING) {
            (context as? Activity)?.let { viewModel.onBreakStarted(it) }
        }
    }

    LaunchedEffect(uiState.error) {
        uiState.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.app_name)) })
        },
        bottomBar = { BannerAdView(modifier = Modifier.fillMaxWidth()) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(8.dp))

            // Category chips row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = uiState.selectedCategory == null,
                    onClick = { viewModel.selectCategory(null) },
                    label = { Text("None") },
                    enabled = !timerState.isActive
                )
                uiState.categories.forEach { category ->
                    FilterChip(
                        selected = uiState.selectedCategory?.id == category.id,
                        onClick = { viewModel.selectCategory(category) },
                        label = { Text(category.name) },
                        enabled = !timerState.isActive
                    )
                }
                IconButton(
                    onClick = { showAddCategory = true },
                    enabled = !timerState.isActive
                ) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.timer_add_category))
                }
            }

            Spacer(Modifier.height(16.dp))

            // Preset chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                uiState.presets.forEach { preset ->
                    FilterChip(
                        selected = uiState.selectedPreset?.id == preset.id,
                        onClick = { viewModel.selectPreset(preset) },
                        label = { Text(preset.name) },
                        enabled = !timerState.isActive
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Circular timer ring + time display
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(260.dp)
            ) {
                TimerRing(
                    progress = timerState.progressFraction,
                    isOvertime = timerState.phase == TimerPhase.OVERTIME,
                    isBreak = timerState.phase == TimerPhase.BREAK_RUNNING ||
                            timerState.phase == TimerPhase.BREAK_PAUSED
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    val label = when (timerState.phase) {
                        TimerPhase.OVERTIME -> stringResource(R.string.timer_overtime)
                        TimerPhase.BREAK_RUNNING, TimerPhase.BREAK_PAUSED -> stringResource(R.string.timer_break)
                        TimerPhase.RUNNING, TimerPhase.PAUSED -> uiState.selectedCategory?.name ?: stringResource(R.string.timer_focus)
                        TimerPhase.IDLE -> uiState.selectedPreset?.name ?: ""
                    }
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = formatMs(timerState.displayMs),
                        fontSize = 52.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        color = when (timerState.phase) {
                            TimerPhase.OVERTIME -> MaterialTheme.colorScheme.secondary
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            // Control buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                when (timerState.phase) {
                    TimerPhase.IDLE -> {
                        FloatingActionButton(
                            onClick = { viewModel.startTimer() },
                            containerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = stringResource(R.string.timer_start))
                        }
                    }
                    TimerPhase.RUNNING, TimerPhase.OVERTIME -> {
                        IconButton(onClick = { viewModel.stopTimer() }) {
                            Icon(Icons.Default.Stop, contentDescription = stringResource(R.string.timer_stop), tint = MaterialTheme.colorScheme.error)
                        }
                        FloatingActionButton(onClick = { viewModel.pauseTimer() }) {
                            Icon(Icons.Default.Pause, contentDescription = stringResource(R.string.timer_pause))
                        }
                    }
                    TimerPhase.PAUSED -> {
                        IconButton(onClick = { viewModel.stopTimer() }) {
                            Icon(Icons.Default.Stop, contentDescription = stringResource(R.string.timer_stop), tint = MaterialTheme.colorScheme.error)
                        }
                        FloatingActionButton(onClick = { viewModel.resumeTimer() }) {
                            Icon(Icons.Default.PlayArrow, contentDescription = stringResource(R.string.timer_resume))
                        }
                    }
                    TimerPhase.BREAK_RUNNING, TimerPhase.BREAK_PAUSED -> {
                        FloatingActionButton(
                            onClick = { viewModel.skipBreak() },
                            containerColor = MaterialTheme.colorScheme.secondary
                        ) {
                            Icon(Icons.Default.SkipNext, contentDescription = stringResource(R.string.timer_skip_break))
                        }
                    }
                }
            }
        }
    }

    if (showAddCategory) {
        AddCategoryDialog(
            onDismiss = { showAddCategory = false },
            onAdd = { name, color ->
                showAddCategory = false
                // Delegate to SettingsViewModel via a shared category repo
            }
        )
    }
}

@Composable
private fun TimerRing(
    progress: Float,
    isOvertime: Boolean,
    isBreak: Boolean,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 300),
        label = "timer_progress"
    )
    val ringColor = when {
        isOvertime -> MaterialTheme.colorScheme.secondary
        isBreak -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.primary
    }
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    Canvas(modifier = modifier.size(260.dp)) {
        val strokeWidth = 16.dp.toPx()
        val radius = size.minDimension / 2f - strokeWidth / 2f
        val topLeft = Offset(center.x - radius, center.y - radius)
        val arcSize = Size(radius * 2, radius * 2)

        // Track
        drawArc(
            color = trackColor,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(strokeWidth, cap = StrokeCap.Round)
        )
        // Progress
        drawArc(
            color = ringColor,
            startAngle = -90f,
            sweepAngle = animatedProgress * 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(strokeWidth, cap = StrokeCap.Round)
        )
    }
}

private fun formatMs(ms: Long): String {
    val totalSec = ms / 1000
    val min = totalSec / 60
    val sec = totalSec % 60
    return "%02d:%02d".format(min, sec)
}
