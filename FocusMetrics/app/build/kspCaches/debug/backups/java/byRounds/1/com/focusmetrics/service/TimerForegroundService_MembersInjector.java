package com.focusmetrics.service;

import com.focusmetrics.domain.usecase.SaveSessionUseCase;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class TimerForegroundService_MembersInjector implements MembersInjector<TimerForegroundService> {
  private final Provider<SaveSessionUseCase> saveSessionUseCaseProvider;

  public TimerForegroundService_MembersInjector(
      Provider<SaveSessionUseCase> saveSessionUseCaseProvider) {
    this.saveSessionUseCaseProvider = saveSessionUseCaseProvider;
  }

  public static MembersInjector<TimerForegroundService> create(
      Provider<SaveSessionUseCase> saveSessionUseCaseProvider) {
    return new TimerForegroundService_MembersInjector(saveSessionUseCaseProvider);
  }

  @Override
  public void injectMembers(TimerForegroundService instance) {
    injectSaveSessionUseCase(instance, saveSessionUseCaseProvider.get());
  }

  @InjectedFieldSignature("com.focusmetrics.service.TimerForegroundService.saveSessionUseCase")
  public static void injectSaveSessionUseCase(TimerForegroundService instance,
      SaveSessionUseCase saveSessionUseCase) {
    instance.saveSessionUseCase = saveSessionUseCase;
  }
}
