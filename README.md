# Android Test Dependency Mismatch Reproduction

This project demonstrates a dependency resolution conflict in Android builds that can lead to a `java.lang.AbstractMethodError` during instrumentation tests.

## The Problem
1.  **Test Pre-Compile-Time:** The `androidTest` pre-compile classpath (`_agp_internal_javaPreCompileDebug_kspClasspath`) resolves a **newer** version of a library (`org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1`). This is pulled in by `androidx.room:room-testing`.

2.  **Test Runtime:** The `androidTest` runtime classpath, however, is aligned with the **main application's** dependency graph due to Gradle's consistent resolution. In this project, the main app's graph is intentionally anchored to an **older** version of the same library (`kotlinx-serialization-json:1.7.3`) via a BOM.
3.  **Different ways to reproduce(Optional):** in the build.gradle.kts you can uncomment any library with "Simulate old library" comment on them and the result will be same
4.  **Workaround(Optional):** If you uncomment `implementation(platform("org.jetbrains.kotlinx:kotlinx-serialization-bom:1.9.0"))` then serialization library will have fixed version.

The result is that code compiled against the newer API (during test compilation) is executed on a device that has the older version of the library. When the test code attempts to call a method that exists in the new version but not the old one, an `AbstractMethodError` is thrown.

## How to Verify

1.  **Run the Tests and See the Crash:**

    Execute the instrumentation tests. The test will fail with a `java.lang.AbstractMethodError`.

    ```sh
    ./gradlew :app:connectedDebugAndroidTest --stacktrace
    ```
