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
public final class GetDropOffRateUseCase_Factory implements Factory<GetDropOffRateUseCase> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  public GetDropOffRateUseCase_Factory(Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
  }

  @Override
  public GetDropOffRateUseCase get() {
    return newInstance(analyticsRepositoryProvider.get());
  }

  public static GetDropOffRateUseCase_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    return new GetDropOffRateUseCase_Factory(analyticsRepositoryProvider);
  }

  public static GetDropOffRateUseCase newInstance(AnalyticsRepository analyticsRepository) {
    return new GetDropOffRateUseCase(analyticsRepository);
  }
}
