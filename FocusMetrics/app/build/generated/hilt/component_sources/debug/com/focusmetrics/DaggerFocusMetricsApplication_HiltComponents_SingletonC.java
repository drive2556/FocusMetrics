package com.focusmetrics;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.focusmetrics.ads.AdManager;
import com.focusmetrics.data.db.AppDatabase;
import com.focusmetrics.data.db.dao.CategoryDao;
import com.focusmetrics.data.db.dao.GoalDao;
import com.focusmetrics.data.db.dao.PresetDao;
import com.focusmetrics.data.db.dao.SessionDao;
import com.focusmetrics.data.repository.AnalyticsRepositoryImpl;
import com.focusmetrics.data.repository.CategoryRepositoryImpl;
import com.focusmetrics.data.repository.GoalRepositoryImpl;
import com.focusmetrics.data.repository.PresetRepositoryImpl;
import com.focusmetrics.data.repository.SessionRepositoryImpl;
import com.focusmetrics.di.DataStoreModule_ProvideDataStoreFactory;
import com.focusmetrics.di.DatabaseModule_ProvideAppDatabaseFactory;
import com.focusmetrics.di.DatabaseModule_ProvideCategoryDaoFactory;
import com.focusmetrics.di.DatabaseModule_ProvideGoalDaoFactory;
import com.focusmetrics.di.DatabaseModule_ProvidePresetDaoFactory;
import com.focusmetrics.di.DatabaseModule_ProvideSessionDaoFactory;
import com.focusmetrics.domain.repository.AnalyticsRepository;
import com.focusmetrics.domain.repository.CategoryRepository;
import com.focusmetrics.domain.repository.GoalRepository;
import com.focusmetrics.domain.repository.PresetRepository;
import com.focusmetrics.domain.repository.SessionRepository;
import com.focusmetrics.domain.usecase.GetCategoryBreakdownUseCase;
import com.focusmetrics.domain.usecase.GetDailyHeatmapUseCase;
import com.focusmetrics.domain.usecase.GetDropOffRateUseCase;
import com.focusmetrics.domain.usecase.GetStreakUseCase;
import com.focusmetrics.domain.usecase.GetWeeklyChartUseCase;
import com.focusmetrics.domain.usecase.SaveSessionUseCase;
import com.focusmetrics.domain.usecase.StartTimerUseCase;
import com.focusmetrics.presentation.analytics.AnalyticsViewModel;
import com.focusmetrics.presentation.analytics.AnalyticsViewModel_HiltModules;
import com.focusmetrics.presentation.onboarding.OnboardingViewModel;
import com.focusmetrics.presentation.onboarding.OnboardingViewModel_HiltModules;
import com.focusmetrics.presentation.settings.SettingsViewModel;
import com.focusmetrics.presentation.settings.SettingsViewModel_HiltModules;
import com.focusmetrics.presentation.streaks.StreaksViewModel;
import com.focusmetrics.presentation.streaks.StreaksViewModel_HiltModules;
import com.focusmetrics.presentation.timer.TimerViewModel;
import com.focusmetrics.presentation.timer.TimerViewModel_HiltModules;
import com.focusmetrics.service.TimerForegroundService;
import com.focusmetrics.service.TimerForegroundService_MembersInjector;
import com.focusmetrics.service.TimerServiceRepository;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerFocusMetricsApplication_HiltComponents_SingletonC {
  private DaggerFocusMetricsApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public FocusMetricsApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements FocusMetricsApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements FocusMetricsApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements FocusMetricsApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements FocusMetricsApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements FocusMetricsApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements FocusMetricsApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements FocusMetricsApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public FocusMetricsApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends FocusMetricsApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends FocusMetricsApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends FocusMetricsApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends FocusMetricsApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>of(LazyClassKeyProvider.com_focusmetrics_presentation_analytics_AnalyticsViewModel, AnalyticsViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_focusmetrics_presentation_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_focusmetrics_presentation_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_focusmetrics_presentation_streaks_StreaksViewModel, StreaksViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_focusmetrics_presentation_timer_TimerViewModel, TimerViewModel_HiltModules.KeyModule.provide()));
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_focusmetrics_presentation_settings_SettingsViewModel = "com.focusmetrics.presentation.settings.SettingsViewModel";

      static String com_focusmetrics_presentation_timer_TimerViewModel = "com.focusmetrics.presentation.timer.TimerViewModel";

      static String com_focusmetrics_presentation_analytics_AnalyticsViewModel = "com.focusmetrics.presentation.analytics.AnalyticsViewModel";

      static String com_focusmetrics_presentation_onboarding_OnboardingViewModel = "com.focusmetrics.presentation.onboarding.OnboardingViewModel";

      static String com_focusmetrics_presentation_streaks_StreaksViewModel = "com.focusmetrics.presentation.streaks.StreaksViewModel";

      @KeepFieldType
      SettingsViewModel com_focusmetrics_presentation_settings_SettingsViewModel2;

      @KeepFieldType
      TimerViewModel com_focusmetrics_presentation_timer_TimerViewModel2;

      @KeepFieldType
      AnalyticsViewModel com_focusmetrics_presentation_analytics_AnalyticsViewModel2;

      @KeepFieldType
      OnboardingViewModel com_focusmetrics_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      StreaksViewModel com_focusmetrics_presentation_streaks_StreaksViewModel2;
    }
  }

  private static final class ViewModelCImpl extends FocusMetricsApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AnalyticsViewModel> analyticsViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<StreaksViewModel> streaksViewModelProvider;

    private Provider<TimerViewModel> timerViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private GetDailyHeatmapUseCase getDailyHeatmapUseCase() {
      return new GetDailyHeatmapUseCase(singletonCImpl.bindAnalyticsRepositoryProvider.get());
    }

    private GetWeeklyChartUseCase getWeeklyChartUseCase() {
      return new GetWeeklyChartUseCase(singletonCImpl.bindAnalyticsRepositoryProvider.get());
    }

    private GetCategoryBreakdownUseCase getCategoryBreakdownUseCase() {
      return new GetCategoryBreakdownUseCase(singletonCImpl.bindAnalyticsRepositoryProvider.get());
    }

    private GetDropOffRateUseCase getDropOffRateUseCase() {
      return new GetDropOffRateUseCase(singletonCImpl.bindAnalyticsRepositoryProvider.get());
    }

    private GetStreakUseCase getStreakUseCase() {
      return new GetStreakUseCase(singletonCImpl.bindAnalyticsRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.analyticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.streaksViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.timerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>of(LazyClassKeyProvider.com_focusmetrics_presentation_analytics_AnalyticsViewModel, ((Provider) analyticsViewModelProvider), LazyClassKeyProvider.com_focusmetrics_presentation_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider), LazyClassKeyProvider.com_focusmetrics_presentation_settings_SettingsViewModel, ((Provider) settingsViewModelProvider), LazyClassKeyProvider.com_focusmetrics_presentation_streaks_StreaksViewModel, ((Provider) streaksViewModelProvider), LazyClassKeyProvider.com_focusmetrics_presentation_timer_TimerViewModel, ((Provider) timerViewModelProvider)));
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_focusmetrics_presentation_analytics_AnalyticsViewModel = "com.focusmetrics.presentation.analytics.AnalyticsViewModel";

      static String com_focusmetrics_presentation_settings_SettingsViewModel = "com.focusmetrics.presentation.settings.SettingsViewModel";

      static String com_focusmetrics_presentation_onboarding_OnboardingViewModel = "com.focusmetrics.presentation.onboarding.OnboardingViewModel";

      static String com_focusmetrics_presentation_streaks_StreaksViewModel = "com.focusmetrics.presentation.streaks.StreaksViewModel";

      static String com_focusmetrics_presentation_timer_TimerViewModel = "com.focusmetrics.presentation.timer.TimerViewModel";

      @KeepFieldType
      AnalyticsViewModel com_focusmetrics_presentation_analytics_AnalyticsViewModel2;

      @KeepFieldType
      SettingsViewModel com_focusmetrics_presentation_settings_SettingsViewModel2;

      @KeepFieldType
      OnboardingViewModel com_focusmetrics_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      StreaksViewModel com_focusmetrics_presentation_streaks_StreaksViewModel2;

      @KeepFieldType
      TimerViewModel com_focusmetrics_presentation_timer_TimerViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.focusmetrics.presentation.analytics.AnalyticsViewModel 
          return (T) new AnalyticsViewModel(singletonCImpl.bindAnalyticsRepositoryProvider.get(), viewModelCImpl.getDailyHeatmapUseCase(), viewModelCImpl.getWeeklyChartUseCase(), viewModelCImpl.getCategoryBreakdownUseCase(), viewModelCImpl.getDropOffRateUseCase());

          case 1: // com.focusmetrics.presentation.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.bindPresetRepositoryProvider.get(), singletonCImpl.bindCategoryRepositoryProvider.get(), singletonCImpl.provideDataStoreProvider.get());

          case 2: // com.focusmetrics.presentation.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.bindCategoryRepositoryProvider.get(), singletonCImpl.bindPresetRepositoryProvider.get(), singletonCImpl.bindSessionRepositoryProvider.get());

          case 3: // com.focusmetrics.presentation.streaks.StreaksViewModel 
          return (T) new StreaksViewModel(singletonCImpl.bindGoalRepositoryProvider.get(), viewModelCImpl.getStreakUseCase(), viewModelCImpl.getDailyHeatmapUseCase());

          case 4: // com.focusmetrics.presentation.timer.TimerViewModel 
          return (T) new TimerViewModel(singletonCImpl.timerServiceRepositoryProvider.get(), singletonCImpl.bindCategoryRepositoryProvider.get(), singletonCImpl.bindPresetRepositoryProvider.get(), new StartTimerUseCase(), singletonCImpl.adManagerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends FocusMetricsApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends FocusMetricsApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    private SaveSessionUseCase saveSessionUseCase() {
      return new SaveSessionUseCase(singletonCImpl.bindSessionRepositoryProvider.get(), singletonCImpl.bindGoalRepositoryProvider.get());
    }

    @Override
    public void injectTimerForegroundService(TimerForegroundService timerForegroundService) {
      injectTimerForegroundService2(timerForegroundService);
    }

    @CanIgnoreReturnValue
    private TimerForegroundService injectTimerForegroundService2(TimerForegroundService instance) {
      TimerForegroundService_MembersInjector.injectSaveSessionUseCase(instance, saveSessionUseCase());
      return instance;
    }
  }

  private static final class SingletonCImpl extends FocusMetricsApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<AppDatabase> provideAppDatabaseProvider;

    private Provider<SessionDao> provideSessionDaoProvider;

    private Provider<AnalyticsRepositoryImpl> analyticsRepositoryImplProvider;

    private Provider<AnalyticsRepository> bindAnalyticsRepositoryProvider;

    private Provider<PresetDao> providePresetDaoProvider;

    private Provider<PresetRepositoryImpl> presetRepositoryImplProvider;

    private Provider<PresetRepository> bindPresetRepositoryProvider;

    private Provider<CategoryDao> provideCategoryDaoProvider;

    private Provider<CategoryRepositoryImpl> categoryRepositoryImplProvider;

    private Provider<CategoryRepository> bindCategoryRepositoryProvider;

    private Provider<DataStore<Preferences>> provideDataStoreProvider;

    private Provider<SessionRepositoryImpl> sessionRepositoryImplProvider;

    private Provider<SessionRepository> bindSessionRepositoryProvider;

    private Provider<GoalDao> provideGoalDaoProvider;

    private Provider<GoalRepositoryImpl> goalRepositoryImplProvider;

    private Provider<GoalRepository> bindGoalRepositoryProvider;

    private Provider<TimerServiceRepository> timerServiceRepositoryProvider;

    private Provider<AdManager> adManagerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideAppDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 2));
      this.provideSessionDaoProvider = DoubleCheck.provider(new SwitchingProvider<SessionDao>(singletonCImpl, 1));
      this.analyticsRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 0);
      this.bindAnalyticsRepositoryProvider = DoubleCheck.provider((Provider) analyticsRepositoryImplProvider);
      this.providePresetDaoProvider = DoubleCheck.provider(new SwitchingProvider<PresetDao>(singletonCImpl, 4));
      this.presetRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 3);
      this.bindPresetRepositoryProvider = DoubleCheck.provider((Provider) presetRepositoryImplProvider);
      this.provideCategoryDaoProvider = DoubleCheck.provider(new SwitchingProvider<CategoryDao>(singletonCImpl, 6));
      this.categoryRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 5);
      this.bindCategoryRepositoryProvider = DoubleCheck.provider((Provider) categoryRepositoryImplProvider);
      this.provideDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<DataStore<Preferences>>(singletonCImpl, 7));
      this.sessionRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 8);
      this.bindSessionRepositoryProvider = DoubleCheck.provider((Provider) sessionRepositoryImplProvider);
      this.provideGoalDaoProvider = DoubleCheck.provider(new SwitchingProvider<GoalDao>(singletonCImpl, 10));
      this.goalRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 9);
      this.bindGoalRepositoryProvider = DoubleCheck.provider((Provider) goalRepositoryImplProvider);
      this.timerServiceRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<TimerServiceRepository>(singletonCImpl, 11));
      this.adManagerProvider = DoubleCheck.provider(new SwitchingProvider<AdManager>(singletonCImpl, 12));
    }

    @Override
    public void injectFocusMetricsApplication(FocusMetricsApplication focusMetricsApplication) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.focusmetrics.data.repository.AnalyticsRepositoryImpl 
          return (T) new AnalyticsRepositoryImpl(singletonCImpl.provideSessionDaoProvider.get());

          case 1: // com.focusmetrics.data.db.dao.SessionDao 
          return (T) DatabaseModule_ProvideSessionDaoFactory.provideSessionDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 2: // com.focusmetrics.data.db.AppDatabase 
          return (T) DatabaseModule_ProvideAppDatabaseFactory.provideAppDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.focusmetrics.data.repository.PresetRepositoryImpl 
          return (T) new PresetRepositoryImpl(singletonCImpl.providePresetDaoProvider.get());

          case 4: // com.focusmetrics.data.db.dao.PresetDao 
          return (T) DatabaseModule_ProvidePresetDaoFactory.providePresetDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 5: // com.focusmetrics.data.repository.CategoryRepositoryImpl 
          return (T) new CategoryRepositoryImpl(singletonCImpl.provideCategoryDaoProvider.get());

          case 6: // com.focusmetrics.data.db.dao.CategoryDao 
          return (T) DatabaseModule_ProvideCategoryDaoFactory.provideCategoryDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 7: // androidx.datastore.core.DataStore<androidx.datastore.preferences.core.Preferences> 
          return (T) DataStoreModule_ProvideDataStoreFactory.provideDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.focusmetrics.data.repository.SessionRepositoryImpl 
          return (T) new SessionRepositoryImpl(singletonCImpl.provideSessionDaoProvider.get(), singletonCImpl.provideCategoryDaoProvider.get());

          case 9: // com.focusmetrics.data.repository.GoalRepositoryImpl 
          return (T) new GoalRepositoryImpl(singletonCImpl.provideGoalDaoProvider.get());

          case 10: // com.focusmetrics.data.db.dao.GoalDao 
          return (T) DatabaseModule_ProvideGoalDaoFactory.provideGoalDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 11: // com.focusmetrics.service.TimerServiceRepository 
          return (T) new TimerServiceRepository(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 12: // com.focusmetrics.ads.AdManager 
          return (T) new AdManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
