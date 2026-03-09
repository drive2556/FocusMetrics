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
public final class GetDailyHeatmapUseCase_Factory implements Factory<GetDailyHeatmapUseCase> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  public GetDailyHeatmapUseCase_Factory(Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
  }

  @Override
  public GetDailyHeatmapUseCase get() {
    return newInstance(analyticsRepositoryProvider.get());
  }

  public static GetDailyHeatmapUseCase_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    return new GetDailyHeatmapUseCase_Factory(analyticsRepositoryProvider);
  }

  public static GetDailyHeatmapUseCase newInstance(AnalyticsRepository analyticsRepository) {
    return new GetDailyHeatmapUseCase(analyticsRepository);
  }
}
