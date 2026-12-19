# MyCar Garage - R8 / ProGuard rules for release builds.
# Most libraries (Room, Hilt, WorkManager, Firebase, ML Kit, Compose, Coil, kotlinx.serialization)
# ship their own consumer rules. The rules below cover app-specific reflection.

# Keep line numbers for readable crash reports, hide original source file names.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
-keepattributes Signature,InnerClasses,EnclosingMethod,*Annotation*

# --- Glance app widget action callbacks are instantiated reflectively ---
-keep class * implements androidx.glance.appwidget.action.ActionCallback { public <init>(); }

# --- Firestore documents mapped with DocumentSnapshot.toObject() (reflection on getters/setters) ---
-keep class com.nibrascode.araba.core.firebase.** { *; }
-keepclassmembers class com.nibrascode.araba.core.firebase.** {
  public <init>();
  public <init>(...);
}

# --- kotlinx.serialization: keep generated serializers for app classes ---
-if @kotlinx.serialization.Serializable class com.nibrascode.araba.**
-keepclassmembers class <1> {
  static <1>$Companion Companion;
}
-if @kotlinx.serialization.Serializable class com.nibrascode.araba.** {
  static **$* *;
}
-keepclassmembers class <2>$<3> {
  kotlinx.serialization.KSerializer serializer(...);
}
-if @kotlinx.serialization.Serializable class com.nibrascode.araba.** {
  public static ** INSTANCE;
}
-keepclassmembers class <1> {
  public static <1> INSTANCE;
  kotlinx.serialization.KSerializer serializer(...);
}
-keepclassmembers class com.nibrascode.araba.** {
  *** Companion;
}

# --- Enums persisted by name (Room converters, backups, DataStore) ---
-keepclassmembers enum com.nibrascode.araba.** {
  public static **[] values();
  public static ** valueOf(java.lang.String);
  **[] $VALUES;
  public *;
}

# --- Firebase AI Logic (Gemini) request/response types ---
-keep class com.google.firebase.ai.type.** { *; }

# --- Credential Manager / Google ID ---
-if class androidx.credentials.CredentialManager
-keep class androidx.credentials.playservices.** { *; }
-keep class com.google.android.libraries.identity.googleid.** { *; }

# Suppress warnings for optional annotation/processor classes not present at runtime.
-dontwarn com.google.errorprone.annotations.**
-dontwarn javax.annotation.**
-dontwarn org.slf4j.**
