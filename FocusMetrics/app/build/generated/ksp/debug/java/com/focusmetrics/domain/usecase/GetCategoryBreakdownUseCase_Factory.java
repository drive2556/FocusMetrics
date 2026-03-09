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
public final class GetCategoryBreakdownUseCase_Factory implements Factory<GetCategoryBreakdownUseCase> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  public GetCategoryBreakdownUseCase_Factory(
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
  }

  @Override
  public GetCategoryBreakdownUseCase get() {
    return newInstance(analyticsRepositoryProvider.get());
  }

  public static GetCategoryBreakdownUseCase_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    return new GetCategoryBreakdownUseCase_Factory(analyticsRepositoryProvider);
  }

  public static GetCategoryBreakdownUseCase newInstance(AnalyticsRepository analyticsRepository) {
    return new GetCategoryBreakdownUseCase(analyticsRepository);
  }
}
