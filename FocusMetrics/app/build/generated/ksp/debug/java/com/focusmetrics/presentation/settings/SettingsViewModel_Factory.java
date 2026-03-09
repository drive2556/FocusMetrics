package com.focusmetrics.presentation.settings;

import com.focusmetrics.domain.repository.CategoryRepository;
import com.focusmetrics.domain.repository.PresetRepository;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<CategoryRepository> categoryRepositoryProvider;

  private final Provider<PresetRepository> presetRepositoryProvider;

  private final Provider<SessionRepository> sessionRepositoryProvider;

  public SettingsViewModel_Factory(Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<PresetRepository> presetRepositoryProvider,
      Provider<SessionRepository> sessionRepositoryProvider) {
    this.categoryRepositoryProvider = categoryRepositoryProvider;
    this.presetRepositoryProvider = presetRepositoryProvider;
    this.sessionRepositoryProvider = sessionRepositoryProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(categoryRepositoryProvider.get(), presetRepositoryProvider.get(), sessionRepositoryProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<PresetRepository> presetRepositoryProvider,
      Provider<SessionRepository> sessionRepositoryProvider) {
    return new SettingsViewModel_Factory(categoryRepositoryProvider, presetRepositoryProvider, sessionRepositoryProvider);
  }

  public static SettingsViewModel newInstance(CategoryRepository categoryRepository,
      PresetRepository presetRepository, SessionRepository sessionRepository) {
    return new SettingsViewModel(categoryRepository, presetRepository, sessionRepository);
  }
}
