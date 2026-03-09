package com.focusmetrics.presentation.streaks;

import com.focusmetrics.domain.repository.GoalRepository;
import com.focusmetrics.domain.usecase.GetDailyHeatmapUseCase;
import com.focusmetrics.domain.usecase.GetStreakUseCase;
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
public final class StreaksViewModel_Factory implements Factory<StreaksViewModel> {
  private final Provider<GoalRepository> goalRepositoryProvider;

  private final Provider<GetStreakUseCase> getStreakUseCaseProvider;

  private final Provider<GetDailyHeatmapUseCase> getDailyHeatmapUseCaseProvider;

  public StreaksViewModel_Factory(Provider<GoalRepository> goalRepositoryProvider,
      Provider<GetStreakUseCase> getStreakUseCaseProvider,
      Provider<GetDailyHeatmapUseCase> getDailyHeatmapUseCaseProvider) {
    this.goalRepositoryProvider = goalRepositoryProvider;
    this.getStreakUseCaseProvider = getStreakUseCaseProvider;
    this.getDailyHeatmapUseCaseProvider = getDailyHeatmapUseCaseProvider;
  }

  @Override
  public StreaksViewModel get() {
    return newInstance(goalRepositoryProvider.get(), getStreakUseCaseProvider.get(), getDailyHeatmapUseCaseProvider.get());
  }

  public static StreaksViewModel_Factory create(Provider<GoalRepository> goalRepositoryProvider,
      Provider<GetStreakUseCase> getStreakUseCaseProvider,
      Provider<GetDailyHeatmapUseCase> getDailyHeatmapUseCaseProvider) {
    return new StreaksViewModel_Factory(goalRepositoryProvider, getStreakUseCaseProvider, getDailyHeatmapUseCaseProvider);
  }

  public static StreaksViewModel newInstance(GoalRepository goalRepository,
      GetStreakUseCase getStreakUseCase, GetDailyHeatmapUseCase getDailyHeatmapUseCase) {
    return new StreaksViewModel(goalRepository, getStreakUseCase, getDailyHeatmapUseCase);
  }
}
