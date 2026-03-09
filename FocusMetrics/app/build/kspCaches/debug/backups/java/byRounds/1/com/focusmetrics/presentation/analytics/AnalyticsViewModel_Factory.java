package com.focusmetrics.presentation.analytics;

import com.focusmetrics.domain.repository.AnalyticsRepository;
import com.focusmetrics.domain.usecase.GetCategoryBreakdownUseCase;
import com.focusmetrics.domain.usecase.GetDailyHeatmapUseCase;
import com.focusmetrics.domain.usecase.GetDropOffRateUseCase;
import com.focusmetrics.domain.usecase.GetWeeklyChartUseCase;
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
public final class AnalyticsViewModel_Factory implements Factory<AnalyticsViewModel> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  private final Provider<GetDailyHeatmapUseCase> getDailyHeatmapUseCaseProvider;

  private final Provider<GetWeeklyChartUseCase> getWeeklyChartUseCaseProvider;

  private final Provider<GetCategoryBreakdownUseCase> getCategoryBreakdownUseCaseProvider;

  private final Provider<GetDropOffRateUseCase> getDropOffRateUseCaseProvider;

  public AnalyticsViewModel_Factory(Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<GetDailyHeatmapUseCase> getDailyHeatmapUseCaseProvider,
      Provider<GetWeeklyChartUseCase> getWeeklyChartUseCaseProvider,
      Provider<GetCategoryBreakdownUseCase> getCategoryBreakdownUseCaseProvider,
      Provider<GetDropOffRateUseCase> getDropOffRateUseCaseProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
    this.getDailyHeatmapUseCaseProvider = getDailyHeatmapUseCaseProvider;
    this.getWeeklyChartUseCaseProvider = getWeeklyChartUseCaseProvider;
    this.getCategoryBreakdownUseCaseProvider = getCategoryBreakdownUseCaseProvider;
    this.getDropOffRateUseCaseProvider = getDropOffRateUseCaseProvider;
  }

  @Override
  public AnalyticsViewModel get() {
    return newInstance(analyticsRepositoryProvider.get(), getDailyHeatmapUseCaseProvider.get(), getWeeklyChartUseCaseProvider.get(), getCategoryBreakdownUseCaseProvider.get(), getDropOffRateUseCaseProvider.get());
  }

  public static AnalyticsViewModel_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<GetDailyHeatmapUseCase> getDailyHeatmapUseCaseProvider,
      Provider<GetWeeklyChartUseCase> getWeeklyChartUseCaseProvider,
      Provider<GetCategoryBreakdownUseCase> getCategoryBreakdownUseCaseProvider,
      Provider<GetDropOffRateUseCase> getDropOffRateUseCaseProvider) {
    return new AnalyticsViewModel_Factory(analyticsRepositoryProvider, getDailyHeatmapUseCaseProvider, getWeeklyChartUseCaseProvider, getCategoryBreakdownUseCaseProvider, getDropOffRateUseCaseProvider);
  }

  public static AnalyticsViewModel newInstance(AnalyticsRepository analyticsRepository,
      GetDailyHeatmapUseCase getDailyHeatmapUseCase, GetWeeklyChartUseCase getWeeklyChartUseCase,
      GetCategoryBreakdownUseCase getCategoryBreakdownUseCase,
      GetDropOffRateUseCase getDropOffRateUseCase) {
    return new AnalyticsViewModel(analyticsRepository, getDailyHeatmapUseCase, getWeeklyChartUseCase, getCategoryBreakdownUseCase, getDropOffRateUseCase);
  }
}
