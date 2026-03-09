package com.focusmetrics.data.repository;

import com.focusmetrics.data.db.dao.PresetDao;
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
public final class PresetRepositoryImpl_Factory implements Factory<PresetRepositoryImpl> {
  private final Provider<PresetDao> presetDaoProvider;

  public PresetRepositoryImpl_Factory(Provider<PresetDao> presetDaoProvider) {
    this.presetDaoProvider = presetDaoProvider;
  }

  @Override
  public PresetRepositoryImpl get() {
    return newInstance(presetDaoProvider.get());
  }

  public static PresetRepositoryImpl_Factory create(Provider<PresetDao> presetDaoProvider) {
    return new PresetRepositoryImpl_Factory(presetDaoProvider);
  }

  public static PresetRepositoryImpl newInstance(PresetDao presetDao) {
    return new PresetRepositoryImpl(presetDao);
  }
}
