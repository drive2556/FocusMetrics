package com.focusmetrics.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class StartTimerUseCase_Factory implements Factory<StartTimerUseCase> {
  @Override
  public StartTimerUseCase get() {
    return newInstance();
  }

  public static StartTimerUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StartTimerUseCase newInstance() {
    return new StartTimerUseCase();
  }

  private static final class InstanceHolder {
    private static final StartTimerUseCase_Factory INSTANCE = new StartTimerUseCase_Factory();
  }
}
