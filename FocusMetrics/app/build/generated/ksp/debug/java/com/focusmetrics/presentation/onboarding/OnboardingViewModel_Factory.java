package com.focusmetrics.presentation.onboarding;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.focusmetrics.domain.repository.CategoryRepository;
import com.focusmetrics.domain.repository.PresetRepository;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<PresetRepository> presetRepositoryProvider;

  private final Provider<CategoryRepository> categoryRepositoryProvider;

  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public OnboardingViewModel_Factory(Provider<PresetRepository> presetRepositoryProvider,
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<DataStore<Preferences>> dataStoreProvider) {
    this.presetRepositoryProvider = presetRepositoryProvider;
    this.categoryRepositoryProvider = categoryRepositoryProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(presetRepositoryProvider.get(), categoryRepositoryProvider.get(), dataStoreProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<PresetRepository> presetRepositoryProvider,
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new OnboardingViewModel_Factory(presetRepositoryProvider, categoryRepositoryProvider, dataStoreProvider);
  }

  public static OnboardingViewModel newInstance(PresetRepository presetRepository,
      CategoryRepository categoryRepository, DataStore<Preferences> dataStore) {
    return new OnboardingViewModel(presetRepository, categoryRepository, dataStore);
  }
}
