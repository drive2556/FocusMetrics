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
public final class GetStreakUseCase_Factory implements Factory<GetStreakUseCase> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  public GetStreakUseCase_Factory(Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
  }

  @Override
  public GetStreakUseCase get() {
    return newInstance(analyticsRepositoryProvider.get());
  }

  public static GetStreakUseCase_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    return new GetStreakUseCase_Factory(analyticsRepositoryProvider);
  }

  public static GetStreakUseCase newInstance(AnalyticsRepository analyticsRepository) {
    return new GetStreakUseCase(analyticsRepository);
  }
}
