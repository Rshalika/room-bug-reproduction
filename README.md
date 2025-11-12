
# Android Test Dependency Mismatch Reproduction

This project demonstrates a dependency resolution conflict in Android builds that can lead to a `java.lang.AbstractMethodError` during instrumentation tests.

## The Problem

In a multi-dependency project, it's possible for different parts of your build to resolve the same library to different versions. This project specifically reproduces a scenario where:

1.  **Test Compile-Time:** The `androidTest` compile classpath resolves a **newer** version of a library (`org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1`). This is pulled in by `androidx.room:room-testing`.

2.  **Test Runtime:** The `androidTest` runtime classpath, however, is aligned with the **main application's** dependency graph due to Gradle's consistent resolution. In this project, the main app's graph is intentionally anchored to an **older** version of the same library (`kotlinx-serialization-json:1.7.3`) via a BOM.

The result is that code compiled against the newer API (during test compilation) is executed on a device that has the older version of the library. When the test code attempts to call a method that exists in the new version but not the old one, an `AbstractMethodError` is thrown.

## How to Verify

1.  **Confirm the Dependency Mismatch:**

    You can see the different versions resolved for the compile and runtime classpaths using the `dependencyInsight` task.

    *   **Test Compile Classpath (shows newer version, e.g., 1.8.1):**
        ```sh
        ./gradlew :app:dependencyInsight --configuration devDebugAndroidTestCompileClasspath --dependency org.jetbrains.kotlinx:kotlinx-serialization-json
        ```

    *   **Test Runtime Classpath (shows older version, e.g., 1.7.3):**
        ```sh
        ./gradlew :app:dependencyInsight --configuration devDebugAndroidTestRuntimeClasspath --dependency org.jetbrains.kotlinx:kotlinx-serialization-json
        ```

2.  **Run the Tests and See the Crash:**

    Execute the instrumentation tests. The test will fail with a `java.lang.AbstractMethodError`.

    ```sh
    ./gradlew :app:connectedDevDebugAndroidTest --stacktrace
    ```
