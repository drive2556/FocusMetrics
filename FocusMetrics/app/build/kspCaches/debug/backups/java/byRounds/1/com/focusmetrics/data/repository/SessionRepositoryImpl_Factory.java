package com.focusmetrics.data.repository;

import com.focusmetrics.data.db.dao.CategoryDao;
import com.focusmetrics.data.db.dao.SessionDao;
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
public final class SessionRepositoryImpl_Factory implements Factory<SessionRepositoryImpl> {
  private final Provider<SessionDao> sessionDaoProvider;

  private final Provider<CategoryDao> categoryDaoProvider;

  public SessionRepositoryImpl_Factory(Provider<SessionDao> sessionDaoProvider,
      Provider<CategoryDao> categoryDaoProvider) {
    this.sessionDaoProvider = sessionDaoProvider;
    this.categoryDaoProvider = categoryDaoProvider;
  }

  @Override
  public SessionRepositoryImpl get() {
    return newInstance(sessionDaoProvider.get(), categoryDaoProvider.get());
  }

  public static SessionRepositoryImpl_Factory create(Provider<SessionDao> sessionDaoProvider,
      Provider<CategoryDao> categoryDaoProvider) {
    return new SessionRepositoryImpl_Factory(sessionDaoProvider, categoryDaoProvider);
  }

  public static SessionRepositoryImpl newInstance(SessionDao sessionDao, CategoryDao categoryDao) {
    return new SessionRepositoryImpl(sessionDao, categoryDao);
  }
}
