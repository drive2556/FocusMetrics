package com.focusmetrics.presentation.onboarding

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusmetrics.domain.model.Category
import com.focusmetrics.domain.model.Preset
import com.focusmetrics.domain.repository.CategoryRepository
import com.focusmetrics.domain.repository.PresetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingUiState(
    val presets: List<Preset> = emptyList(),
    val categories: List<Category> = emptyList(),
    val selectedPresetId: Long? = null,
    val selectedCategoryIds: Set<Long> = emptySet()
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val presetRepository: PresetRepository,
    private val categoryRepository: CategoryRepository,
    private val dataStore: DataStore<Preferences>
) : ViewModel() {

    companion object {
        val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
    }

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    init {
        presetRepository.getAll()
            .onEach { presets ->
                val defaultId = presets.firstOrNull { it.isDefault }?.id ?: presets.firstOrNull()?.id
                _uiState.value = _uiState.value.copy(
                    presets = presets,
                    selectedPresetId = _uiState.value.selectedPresetId ?: defaultId
                )
            }
            .launchIn(viewModelScope)

        categoryRepository.getAll()
            .onEach { cats ->
                val defaultIds = cats.filter { it.isDefault }.map { it.id }.toSet()
                _uiState.value = _uiState.value.copy(
                    categories = cats,
                    selectedCategoryIds = if (_uiState.value.selectedCategoryIds.isEmpty()) defaultIds
                    else _uiState.value.selectedCategoryIds
                )
            }
            .launchIn(viewModelScope)
    }

    fun selectPreset(presetId: Long) {
        _uiState.value = _uiState.value.copy(selectedPresetId = presetId)
    }

    fun toggleCategory(categoryId: Long) {
        val current = _uiState.value.selectedCategoryIds.toMutableSet()
        if (current.contains(categoryId)) current.remove(categoryId) else current.add(categoryId)
        _uiState.value = _uiState.value.copy(selectedCategoryIds = current)
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            dataStore.edit { prefs -> prefs[ONBOARDING_COMPLETE] = true }
        }
    }
}
