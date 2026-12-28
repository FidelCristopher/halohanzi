# HaloHanzi Release ProGuard / R8 Rules
# Keep all data models, enums, and repository structures intact during shrinking/obfuscation.

# Keep Kotlin Metadata & Data Models
-keepattributes *Annotation*, Signature, InnerClasses, EnclosingMethod
-keep class com.example.chineselearning.data.model.** { *; }
-keepclassmembers enum com.example.chineselearning.data.model.** {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Keep Curriculum & Repository entry points
-keep class com.example.chineselearning.data.repository.** { *; }

# Keep Jetpack Compose & AndroidX reflection hooks
-dontwarn androidx.compose.**
-dontwarn kotlin.**
