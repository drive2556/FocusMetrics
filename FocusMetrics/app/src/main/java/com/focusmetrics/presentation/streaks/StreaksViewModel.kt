package com.focusmetrics.presentation.streaks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusmetrics.domain.model.Goal
import com.focusmetrics.domain.model.HeatmapDay
import com.focusmetrics.domain.repository.GoalRepository
import com.focusmetrics.domain.usecase.GetDailyHeatmapUseCase
import com.focusmetrics.domain.usecase.GetStreakUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

data class StreaksUiState(
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val todayGoal: Goal? = null,
    val weekHeatmap: List<HeatmapDay> = emptyList(),
    val isLoading: Boolean = false,
    val showGoalDialog: Boolean = false
)

@HiltViewModel
class StreaksViewModel @Inject constructor(
    private val goalRepository: GoalRepository,
    private val getStreakUseCase: GetStreakUseCase,
    private val getDailyHeatmapUseCase: GetDailyHeatmapUseCase
) : ViewModel() {

    private val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private val today = sdf.format(Calendar.getInstance().time)

    private val _uiState = MutableStateFlow(StreaksUiState(isLoading = true))
    val uiState: StateFlow<StreaksUiState> = _uiState.asStateFlow()

    init {
        goalRepository.getForDate(today)
            .onEach { goal ->
                val todayGoal = goal ?: Goal(today, 60, 0) // Default 60 min/day
                _uiState.value = _uiState.value.copy(todayGoal = todayGoal)
            }
            .launchIn(viewModelScope)

        loadStreaksAndHeatmap()
    }

    fun loadStreaksAndHeatmap() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val streakResult = getStreakUseCase()

            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, -6)
            val fromDay = sdf.format(cal.time)
            val heatmap = getDailyHeatmapUseCase(fromDay, today)

            _uiState.value = _uiState.value.copy(
                currentStreak = streakResult.currentStreak,
                longestStreak = streakResult.longestStreak,
                weekHeatmap = heatmap,
                isLoading = false
            )
        }
    }

    fun showGoalDialog() {
        _uiState.value = _uiState.value.copy(showGoalDialog = true)
    }

    fun dismissGoalDialog() {
        _uiState.value = _uiState.value.copy(showGoalDialog = false)
    }

    fun saveGoal(targetMinutes: Int) {
        viewModelScope.launch {
            val existing = goalRepository.getForDateOnce(today)
            goalRepository.upsert(
                Goal(
                    dateDay = today,
                    targetMinutes = targetMinutes,
                    achievedMinutes = existing?.achievedMinutes ?: 0
                )
            )
            _uiState.value = _uiState.value.copy(showGoalDialog = false)
        }
    }
}
