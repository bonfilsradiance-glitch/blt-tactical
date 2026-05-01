# Firebase
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**

# GSON
-keepattributes Signature
-keepattributes *Annotation*
-keep class sun.misc.Unsafe { *; }
-keep class com.google.gson.** { *; }
-keepclassmembers class ** {
    @com.google.gson.annotations.SerializedName <fields>;
}

# OkHttp
-keep class okhttp3.** { *; }
-dontwarn okhttp3.**

# App specific
-keep class com.blt.tactical.** { *; }
-keep class com.blt.tactical.firebase.** { *; }
-keep class com.blt.tactical.services.** { *; }

# Keep model classes
-keep class com.blt.tactical.models.** { *; }
-keep class com.blt.tactical.data.** { *; }

# Preserve line numbers for crash reporting
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile