package com.focusmetrics.domain.usecase

import com.focusmetrics.domain.model.Preset
import javax.inject.Inject

class StartTimerUseCase @Inject constructor() {
    data class Params(
        val preset: Preset,
        val categoryId: Long?,
        val categoryName: String?
    )

    operator fun invoke(params: Params): ValidationResult {
        if (params.preset.durationMs <= 0) {
            return ValidationResult.Error("Preset duration must be > 0")
        }
        return ValidationResult.Success
    }

    sealed class ValidationResult {
        object Success : ValidationResult()
        data class Error(val message: String) : ValidationResult()
    }
}
