package com.focusmetrics.domain.usecase;

import com.focusmetrics.domain.repository.AnalyticsRepository;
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
public final class GetWeeklyChartUseCase_Factory implements Factory<GetWeeklyChartUseCase> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  public GetWeeklyChartUseCase_Factory(Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
  }

  @Override
  public GetWeeklyChartUseCase get() {
    return newInstance(analyticsRepositoryProvider.get());
  }

  public static GetWeeklyChartUseCase_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    return new GetWeeklyChartUseCase_Factory(analyticsRepositoryProvider);
  }

  public static GetWeeklyChartUseCase newInstance(AnalyticsRepository analyticsRepository) {
    return new GetWeeklyChartUseCase(analyticsRepository);
  }
}
