package com.focusmetrics.presentation.timer

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusmetrics.ads.AdManager
import com.focusmetrics.domain.model.Category
import com.focusmetrics.domain.model.Preset
import com.focusmetrics.domain.model.TimerPhase
import com.focusmetrics.domain.model.TimerState
import com.focusmetrics.domain.repository.CategoryRepository
import com.focusmetrics.domain.repository.PresetRepository
import com.focusmetrics.domain.usecase.StartTimerUseCase
import com.focusmetrics.service.TimerServiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TimerUiState(
    val timerState: TimerState = TimerState(),
    val categories: List<Category> = emptyList(),
    val presets: List<Preset> = emptyList(),
    val selectedCategory: Category? = null,
    val selectedPreset: Preset? = null,
    val error: String? = null
)

@HiltViewModel
class TimerViewModel @Inject constructor(
    private val timerServiceRepository: TimerServiceRepository,
    private val categoryRepository: CategoryRepository,
    private val presetRepository: PresetRepository,
    private val startTimerUseCase: StartTimerUseCase,
    private val adManager: AdManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    val timerState: StateFlow<TimerState> = timerServiceRepository.timerState

    init {
        // Load categories
        categoryRepository.getAll()
            .onEach { cats -> _uiState.value = _uiState.value.copy(categories = cats) }
            .launchIn(viewModelScope)

        // Load presets
        presetRepository.getAll()
            .onEach { presets ->
                val defaultPreset = presets.firstOrNull { it.isDefault } ?: presets.firstOrNull()
                _uiState.value = _uiState.value.copy(
                    presets = presets,
                    selectedPreset = _uiState.value.selectedPreset ?: defaultPreset
                )
            }
            .launchIn(viewModelScope)

        // Watch for break start to show interstitial
        var previousPhase = TimerPhase.IDLE
        timerServiceRepository.timerState
            .onEach { state ->
                if (previousPhase != TimerPhase.BREAK_RUNNING && state.phase == TimerPhase.BREAK_RUNNING) {
                    // Interstitial shown from Activity context — handled by screen
                    _uiState.value = _uiState.value.copy(timerState = state)
                }
                previousPhase = state.phase
                _uiState.value = _uiState.value.copy(timerState = state)
            }
            .launchIn(viewModelScope)
    }

    fun selectCategory(category: Category?) {
        _uiState.value = _uiState.value.copy(selectedCategory = category)
    }

    fun selectPreset(preset: Preset) {
        _uiState.value = _uiState.value.copy(selectedPreset = preset)
    }

    fun startTimer() {
        val preset = _uiState.value.selectedPreset ?: return
        val category = _uiState.value.selectedCategory
        val validation = startTimerUseCase(
            StartTimerUseCase.Params(preset, category?.id, category?.name)
        )
        if (validation is StartTimerUseCase.ValidationResult.Error) {
            _uiState.value = _uiState.value.copy(error = validation.message)
            return
        }
        timerServiceRepository.startTimer(
            plannedMs = preset.durationMs,
            breakMs = preset.breakDurationMs,
            categoryId = category?.id,
            categoryName = category?.name,
            presetId = preset.id
        )
    }

    fun pauseTimer() = timerServiceRepository.pauseTimer()
    fun resumeTimer() = timerServiceRepository.resumeTimer()
    fun stopTimer() = timerServiceRepository.stopTimer()
    fun skipBreak() = timerServiceRepository.skipBreak()

    fun onBreakStarted(activity: Activity) {
        adManager.showInterstitialIfReady(activity)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
