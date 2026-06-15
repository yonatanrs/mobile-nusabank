# NusaBank release hardening rules.
# Release build enables R8 minify and resource shrink in app/build.gradle.kts.

# Keep Retrofit service interfaces and annotations used at runtime.
-keep interface com.yonatan.nusabank.data.remote.api.** { *; }
-keepattributes Signature, InnerClasses, EnclosingMethod, RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations, AnnotationDefault
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-dontwarn javax.annotation.**
-dontwarn kotlin.Unit
-dontwarn retrofit2.KotlinExtensions
-dontwarn retrofit2.KotlinExtensions$*

# Keep Moshi generated adapters and DTO models.
-keep class com.squareup.moshi.adapters.** { *; }
-keep class com.yonatan.nusabank.data.remote.dto.** { *; }
-keep class **JsonAdapter { *; }
-dontwarn org.jetbrains.annotations.**

# Keep Room generated database metadata.
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers class * {
    @androidx.room.* <fields>;
    @androidx.room.* <methods>;
}

# Keep Hilt entry points and generated components stable during release shrinking.
-keep class dagger.hilt.** { *; }
-keep class hilt_aggregated_deps.** { *; }
-keep class *_HiltModules* { *; }
-keep class * extends dagger.hilt.android.HiltAndroidApp
-keep class * extends androidx.lifecycle.ViewModel

# Keep domain models readable in logs and tests.
-keep class com.yonatan.nusabank.domain.model.** { *; }
