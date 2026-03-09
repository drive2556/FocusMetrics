package com.focusmetrics.presentation.timer;

import com.focusmetrics.ads.AdManager;
import com.focusmetrics.domain.repository.CategoryRepository;
import com.focusmetrics.domain.repository.PresetRepository;
import com.focusmetrics.domain.usecase.StartTimerUseCase;
import com.focusmetrics.service.TimerServiceRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class TimerViewModel_Factory implements Factory<TimerViewModel> {
  private final Provider<TimerServiceRepository> timerServiceRepositoryProvider;

  private final Provider<CategoryRepository> categoryRepositoryProvider;

  private final Provider<PresetRepository> presetRepositoryProvider;

  private final Provider<StartTimerUseCase> startTimerUseCaseProvider;

  private final Provider<AdManager> adManagerProvider;

  public TimerViewModel_Factory(Provider<TimerServiceRepository> timerServiceRepositoryProvider,
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<PresetRepository> presetRepositoryProvider,
      Provider<StartTimerUseCase> startTimerUseCaseProvider,
      Provider<AdManager> adManagerProvider) {
    this.timerServiceRepositoryProvider = timerServiceRepositoryProvider;
    this.categoryRepositoryProvider = categoryRepositoryProvider;
    this.presetRepositoryProvider = presetRepositoryProvider;
    this.startTimerUseCaseProvider = startTimerUseCaseProvider;
    this.adManagerProvider = adManagerProvider;
  }

  @Override
  public TimerViewModel get() {
    return newInstance(timerServiceRepositoryProvider.get(), categoryRepositoryProvider.get(), presetRepositoryProvider.get(), startTimerUseCaseProvider.get(), adManagerProvider.get());
  }

  public static TimerViewModel_Factory create(
      Provider<TimerServiceRepository> timerServiceRepositoryProvider,
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<PresetRepository> presetRepositoryProvider,
      Provider<StartTimerUseCase> startTimerUseCaseProvider,
      Provider<AdManager> adManagerProvider) {
    return new TimerViewModel_Factory(timerServiceRepositoryProvider, categoryRepositoryProvider, presetRepositoryProvider, startTimerUseCaseProvider, adManagerProvider);
  }

  public static TimerViewModel newInstance(TimerServiceRepository timerServiceRepository,
      CategoryRepository categoryRepository, PresetRepository presetRepository,
      StartTimerUseCase startTimerUseCase, AdManager adManager) {
    return new TimerViewModel(timerServiceRepository, categoryRepository, presetRepository, startTimerUseCase, adManager);
  }
}
