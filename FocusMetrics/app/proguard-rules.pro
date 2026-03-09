# Add project specific ProGuard rules here.

# Keep Room entities
-keep class com.focusmetrics.data.db.entity.** { *; }

# Keep domain models
-keep class com.focusmetrics.domain.model.** { *; }

# AdMob
-keep class com.google.android.gms.ads.** { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-keep @dagger.hilt.android.lifecycle.HiltViewModel class * { *; }

# Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
