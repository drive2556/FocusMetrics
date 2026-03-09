package com.focusmetrics.data.repository;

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
public final class AnalyticsRepositoryImpl_Factory implements Factory<AnalyticsRepositoryImpl> {
  private final Provider<SessionDao> sessionDaoProvider;

  public AnalyticsRepositoryImpl_Factory(Provider<SessionDao> sessionDaoProvider) {
    this.sessionDaoProvider = sessionDaoProvider;
  }

  @Override
  public AnalyticsRepositoryImpl get() {
    return newInstance(sessionDaoProvider.get());
  }

  public static AnalyticsRepositoryImpl_Factory create(Provider<SessionDao> sessionDaoProvider) {
    return new AnalyticsRepositoryImpl_Factory(sessionDaoProvider);
  }

  public static AnalyticsRepositoryImpl newInstance(SessionDao sessionDao) {
    return new AnalyticsRepositoryImpl(sessionDao);
  }
}
