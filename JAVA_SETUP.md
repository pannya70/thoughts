# Java Version Setup for Android Development

## Current Issue

Your system has Java 25 installed, but Gradle 8.10 (required for Android development) only supports up to Java 23.

## Solution: Install JDK 21

Run these commands to install and switch to JDK 21:

```bash
# Install JDK 21
sudo pacman -S jdk21-openjdk

# Switch to JDK 21
sudo archlinux-java set java-21-openjdk

# Verify the change
java -version
```

You should see output like:
```
openjdk version "21.0.x"
```

## Alternative: Use JDK 17

If you prefer JDK 17 (also compatible):

```bash
# Install JDK 17
sudo pacman -S jdk17-openjdk

# Switch to JDK 17
sudo archlinux-java set java-17-openjdk
```

## After Switching Java Version

Once you've switched to JDK 17 or 21, you can build the app:

```bash
cd /home/pannya/Documents/Projects/HelloWorld
./gradlew clean assembleDebug
```

## Why This Matters

- Android Gradle Plugin and Kotlin compiler have specific Java version requirements
- Java 25 is too new and not yet supported by the Android build tools
- JDK 17 or 21 are the recommended versions for Android development

## Switching Back to Java 25 Later

If you need Java 25 for other projects:

```bash
sudo archlinux-java set java-25-openjdk
```
