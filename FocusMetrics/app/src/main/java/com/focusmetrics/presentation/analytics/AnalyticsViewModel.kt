package com.focusmetrics.presentation.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusmetrics.domain.model.AnalyticsData
import com.focusmetrics.domain.model.CategoryData
import com.focusmetrics.domain.model.DropOffData
import com.focusmetrics.domain.model.HeatmapDay
import com.focusmetrics.domain.model.WeeklyData
import com.focusmetrics.domain.repository.AnalyticsRepository
import com.focusmetrics.domain.usecase.GetCategoryBreakdownUseCase
import com.focusmetrics.domain.usecase.GetDailyHeatmapUseCase
import com.focusmetrics.domain.usecase.GetDropOffRateUseCase
import com.focusmetrics.domain.usecase.GetWeeklyChartUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

enum class DateRangeOption { TODAY, THIS_WEEK, THIS_MONTH, CUSTOM }

data class AnalyticsUiState(
    val isLoading: Boolean = false,
    val dateRange: DateRangeOption = DateRangeOption.THIS_WEEK,
    val customFromMs: Long? = null,
    val customToMs: Long? = null,
    val analytics: AnalyticsData = AnalyticsData(),
    val heatmapDays: List<HeatmapDay> = emptyList(),
    val weeklyData: List<WeeklyData> = emptyList(),
    val categoryData: List<CategoryData> = emptyList(),
    val dropOffData: List<DropOffData> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository,
    private val getDailyHeatmapUseCase: GetDailyHeatmapUseCase,
    private val getWeeklyChartUseCase: GetWeeklyChartUseCase,
    private val getCategoryBreakdownUseCase: GetCategoryBreakdownUseCase,
    private val getDropOffRateUseCase: GetDropOffRateUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AnalyticsUiState())
    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()

    private val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    init {
        loadAnalytics()
    }

    fun setDateRange(option: DateRangeOption) {
        _uiState.value = _uiState.value.copy(dateRange = option)
        loadAnalytics()
    }

    fun setCustomRange(fromMs: Long, toMs: Long) {
        _uiState.value = _uiState.value.copy(
            dateRange = DateRangeOption.CUSTOM,
            customFromMs = fromMs,
            customToMs = toMs
        )
        loadAnalytics()
    }

    fun loadAnalytics() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val (fromMs, toMs) = getDateRangeMs()
                val fromDay = sdf.format(java.util.Date(fromMs))
                val toDay = sdf.format(java.util.Date(toMs))

                val stats = analyticsRepository.getCompletionStats(fromMs, toMs)
                val heatmap = getDailyHeatmapUseCase(fromDay, toDay)
                val weekly = getWeeklyChartUseCase(fromMs, toMs)
                val categories = getCategoryBreakdownUseCase(fromMs, toMs)
                val dropOff = getDropOffRateUseCase(fromMs, toMs)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    analytics = AnalyticsData(
                        totalMinutes = stats?.totalMinutes ?: 0,
                        sessionsCompleted = stats?.completedSessions ?: 0,
                        totalSessions = stats?.totalSessions ?: 0,
                        avgSessionMinutes = stats?.avgMinutes ?: 0.0,
                        completionRate = if ((stats?.totalSessions ?: 0) > 0)
                            (stats!!.completedSessions.toFloat() / stats.totalSessions) else 0f,
                        heatmapData = heatmap,
                        weeklyMinutes = weekly,
                        categoryBreakdown = categories,
                        dropOffData = dropOff
                    ),
                    heatmapDays = heatmap,
                    weeklyData = weekly,
                    categoryData = categories,
                    dropOffData = dropOff
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }

    private fun getDateRangeMs(): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        val toMs = cal.timeInMillis

        return when (_uiState.value.dateRange) {
            DateRangeOption.TODAY -> {
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.set(Calendar.MINUTE, 0)
                cal.set(Calendar.SECOND, 0)
                cal.set(Calendar.MILLISECOND, 0)
                cal.timeInMillis to toMs
            }
            DateRangeOption.THIS_WEEK -> {
                cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.set(Calendar.MINUTE, 0)
                cal.set(Calendar.SECOND, 0)
                cal.set(Calendar.MILLISECOND, 0)
                cal.timeInMillis to toMs
            }
            DateRangeOption.THIS_MONTH -> {
                cal.set(Calendar.DAY_OF_MONTH, 1)
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.set(Calendar.MINUTE, 0)
                cal.set(Calendar.SECOND, 0)
                cal.set(Calendar.MILLISECOND, 0)
                cal.timeInMillis to toMs
            }
            DateRangeOption.CUSTOM -> {
                (_uiState.value.customFromMs ?: toMs - 7 * 86_400_000L) to
                        (_uiState.value.customToMs ?: toMs)
            }
        }
    }
}
