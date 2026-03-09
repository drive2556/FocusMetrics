package com.focusmetrics.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusmetrics.domain.model.Category
import com.focusmetrics.domain.model.Preset
import com.focusmetrics.domain.model.Session
import com.focusmetrics.domain.repository.CategoryRepository
import com.focusmetrics.domain.repository.PresetRepository
import com.focusmetrics.domain.repository.SessionRepository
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

data class SettingsUiState(
    val categories: List<Category> = emptyList(),
    val presets: List<Preset> = emptyList(),
    val sessions: List<Session> = emptyList(),
    val historyFilter: HistoryFilter = HistoryFilter.ALL
)

enum class HistoryFilter { ALL, COMPLETED, PARTIAL }

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository,
    private val presetRepository: PresetRepository,
    private val sessionRepository: SessionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        categoryRepository.getAll()
            .onEach { _uiState.value = _uiState.value.copy(categories = it) }
            .launchIn(viewModelScope)

        presetRepository.getAll()
            .onEach { _uiState.value = _uiState.value.copy(presets = it) }
            .launchIn(viewModelScope)

        sessionRepository.getAll()
            .onEach { _uiState.value = _uiState.value.copy(sessions = it) }
            .launchIn(viewModelScope)
    }

    // Categories
    fun addCategory(name: String, colorHex: String) {
        viewModelScope.launch {
            categoryRepository.insert(Category(name = name, colorHex = colorHex))
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch { categoryRepository.update(category) }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch { categoryRepository.delete(category) }
    }

    // Presets
    fun addPreset(name: String, durationMs: Long, breakMs: Long) {
        viewModelScope.launch {
            presetRepository.insert(Preset(name = name, durationMs = durationMs, breakDurationMs = breakMs))
        }
    }

    fun updatePreset(preset: Preset) {
        viewModelScope.launch { presetRepository.update(preset) }
    }

    fun deletePreset(preset: Preset) {
        viewModelScope.launch { presetRepository.delete(preset) }
    }

    // History filter
    fun setHistoryFilter(filter: HistoryFilter) {
        _uiState.value = _uiState.value.copy(historyFilter = filter)
    }

    val filteredSessions: List<Session>
        get() = when (_uiState.value.historyFilter) {
            HistoryFilter.ALL -> _uiState.value.sessions
            HistoryFilter.COMPLETED -> _uiState.value.sessions.filter { it.isCompleted }
            HistoryFilter.PARTIAL -> _uiState.value.sessions.filter { !it.isCompleted }
        }
}
