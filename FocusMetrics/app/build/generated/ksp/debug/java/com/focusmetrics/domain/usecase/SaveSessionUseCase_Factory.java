package com.focusmetrics.domain.usecase;

import com.focusmetrics.domain.repository.GoalRepository;
import com.focusmetrics.domain.repository.SessionRepository;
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
public final class SaveSessionUseCase_Factory implements Factory<SaveSessionUseCase> {
  private final Provider<SessionRepository> sessionRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  public SaveSessionUseCase_Factory(Provider<SessionRepository> sessionRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    this.sessionRepositoryProvider = sessionRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
  }

  @Override
  public SaveSessionUseCase get() {
    return newInstance(sessionRepositoryProvider.get(), goalRepositoryProvider.get());
  }

  public static SaveSessionUseCase_Factory create(
      Provider<SessionRepository> sessionRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    return new SaveSessionUseCase_Factory(sessionRepositoryProvider, goalRepositoryProvider);
  }

  public static SaveSessionUseCase newInstance(SessionRepository sessionRepository,
      GoalRepository goalRepository) {
    return new SaveSessionUseCase(sessionRepository, goalRepository);
  }
}
