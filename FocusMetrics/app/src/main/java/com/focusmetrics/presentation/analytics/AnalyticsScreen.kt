package com.focusmetrics.presentation.analytics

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.focusmetrics.R
import com.focusmetrics.ads.BannerAdView
import com.focusmetrics.domain.model.CategoryData
import com.focusmetrics.domain.model.HeatmapDay
import com.focusmetrics.domain.model.WeeklyData
import com.focusmetrics.presentation.theme.HeatMax
import com.focusmetrics.presentation.theme.HeatHigh
import com.focusmetrics.presentation.theme.HeatMid
import com.focusmetrics.presentation.theme.HeatLow
import com.focusmetrics.presentation.theme.HeatNone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.analytics_tab_heatmap),
        stringResource(R.string.analytics_tab_weekly),
        stringResource(R.string.analytics_tab_categories),
        stringResource(R.string.analytics_tab_dropoff)
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.analytics_title)) }) },
        bottomBar = { BannerAdView(modifier = Modifier.fillMaxWidth()) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Date range chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DateRangeOption.values().forEach { option ->
                    FilterChip(
                        selected = uiState.dateRange == option,
                        onClick = { viewModel.setDateRange(option) },
                        label = {
                            Text(when (option) {
                                DateRangeOption.TODAY -> stringResource(R.string.analytics_today)
                                DateRangeOption.THIS_WEEK -> stringResource(R.string.analytics_this_week)
                                DateRangeOption.THIS_MONTH -> stringResource(R.string.analytics_this_month)
                                DateRangeOption.CUSTOM -> stringResource(R.string.analytics_custom)
                            })
                        }
                    )
                }
            }

            // Summary stats row
            SummaryStatsRow(
                totalMinutes = uiState.analytics.totalMinutes,
                sessionsCompleted = uiState.analytics.sessionsCompleted,
                completionRate = uiState.analytics.completionRate,
                avgMinutes = uiState.analytics.avgSessionMinutes
            )

            // Tab row
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            if (uiState.isLoading) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        when (selectedTab) {
                            0 -> HeatmapTab(days = uiState.heatmapDays)
                            1 -> WeeklyTab(data = uiState.weeklyData)
                            2 -> CategoriesTab(data = uiState.categoryData)
                            3 -> DropOffTab(data = uiState.dropOffData)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryStatsRow(
    totalMinutes: Long,
    sessionsCompleted: Int,
    completionRate: Float,
    avgMinutes: Double
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatItem(label = "Total", value = "${totalMinutes}m")
        StatItem(label = "Done", value = "$sessionsCompleted")
        StatItem(label = "Rate", value = "${(completionRate * 100).toInt()}%")
        StatItem(label = "Avg", value = "${avgMinutes.toInt()}m")
    }
}

@Composable
private fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun HeatmapTab(days: List<HeatmapDay>) {
    if (days.isEmpty()) {
        Text(
            text = "No data for selected period",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = 32.dp)
        )
        return
    }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Daily Activity", style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(12.dp))
            // 7-column grid
            val chunks = days.chunked(7)
            chunks.forEach { week ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    week.forEach { day ->
                        val color = when (day.intensity) {
                            0 -> HeatNone
                            1 -> HeatLow
                            2 -> HeatMid
                            3 -> HeatHigh
                            else -> HeatMax
                        }
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(MaterialTheme.shapes.small)
                                .background(color)
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun WeeklyTab(data: List<WeeklyData>) {
    val dayLabels = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
    val maxMinutes = data.maxOfOrNull { it.totalMinutes }?.coerceAtLeast(1L) ?: 1L

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Minutes by Day of Week", style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                data.forEach { day ->
                    val fraction = day.totalMinutes.toFloat() / maxMinutes
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(36.dp)
                    ) {
                        Text("${day.totalMinutes}m", style = MaterialTheme.typography.labelSmall)
                        Spacer(Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height((fraction * 120).dp.coerceAtLeast(4.dp))
                                .background(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.shapes.small
                                )
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(dayLabels[day.dayOfWeek], style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoriesTab(data: List<CategoryData>) {
    if (data.isEmpty()) {
        Text("No category data", color = MaterialTheme.colorScheme.onSurfaceVariant)
        return
    }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Category Breakdown", style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(12.dp))
            data.forEach { cat ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val color = runCatching {
                        Color(android.graphics.Color.parseColor(cat.colorHex))
                    }.getOrDefault(MaterialTheme.colorScheme.primary)
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(color)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(cat.categoryName, modifier = Modifier.weight(1f))
                    Text("${cat.totalMinutes}m · ${(cat.fraction * 100).toInt()}%",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                // Progress bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.small)
                ) {
                    val color = runCatching {
                        Color(android.graphics.Color.parseColor(cat.colorHex))
                    }.getOrDefault(MaterialTheme.colorScheme.primary)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(cat.fraction)
                            .height(4.dp)
                            .background(color, MaterialTheme.shapes.small)
                    )
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun DropOffTab(data: List<com.focusmetrics.domain.model.DropOffData>) {
    if (data.isEmpty()) {
        Text("No incomplete sessions", color = MaterialTheme.colorScheme.onSurfaceVariant)
        return
    }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Completion Rate by Planned Duration", style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(12.dp))
            data.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("${item.plannedMinutes}m", modifier = Modifier.width(48.dp), style = MaterialTheme.typography.bodySmall)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(8.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.small)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(item.completionRate)
                                .height(8.dp)
                                .background(MaterialTheme.colorScheme.primary, MaterialTheme.shapes.small)
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Text("${(item.completionRate * 100).toInt()}%", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
