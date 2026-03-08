# Android Studio Setup Guide

## Configure Java Version in Android Studio

Since your system has Java 25 (which isn't supported), you need to configure Android Studio to use its embedded JDK or JDK 21.

### Step-by-Step Instructions

1. **Open the project in Android Studio**:
   - Launch Android Studio
   - Click **File → Open**
   - Navigate to `/home/pannya/Documents/Projects/HelloWorld`
   - Click **OK**

2. **Configure Gradle JDK**:
   - Go to **File → Settings** (or press `Ctrl+Alt+S`)
   - Navigate to: **Build, Execution, Deployment → Build Tools → Gradle**
   - Look for the **Gradle JDK** dropdown
   - Select one of these options:
     - **Embedded JDK (jbr-17)** ← Recommended (Android Studio's built-in JDK)
     - **JAVA_HOME** (if it points to JDK 21)
     - **java-21-openjdk** (if listed)
   - Click **Apply** and **OK**

3. **Sync Gradle**:
   - Click **File → Sync Project with Gradle Files**
   - Or click the elephant icon in the toolbar
   - Wait for sync to complete (watch the bottom status bar)

4. **Build the app**:
   - Click **Build → Make Project** (or press `Ctrl+F9`)
   - Or click the green **Run** button (▶️) to build and run

### If JDK 21 is Not in the List

1. In the **Gradle JDK** dropdown, click **Add JDK...**
2. Navigate to `/usr/lib/jvm/java-21-openjdk`
3. Click **OK**
4. Select the newly added JDK from the dropdown
5. Click **Apply** and **OK**

### Visual Guide

```
File → Settings
  └─ Build, Execution, Deployment
      └─ Build Tools
          └─ Gradle
              └─ Gradle JDK: [Select "Embedded JDK (jbr-17)"]
```

### Verify It's Working

After configuring:

1. Look at the **Build** output panel (bottom of Android Studio)
2. You should see tasks executing without Java version errors
3. The build should complete successfully

### Alternative: Set JAVA_HOME Environment Variable

If you prefer to set it system-wide for Android Studio:

1. Create/edit `~/.config/environment.d/java.conf`:
   ```bash
   JAVA_HOME=/usr/lib/jvm/java-21-openjdk
   ```

2. Restart your session (log out and back in)

3. Launch Android Studio - it will now use JDK 21

## Running on Your Phone

Once the build succeeds:

1. **Connect your phone** via USB
2. **Enable USB debugging** (see README.md for instructions)
3. **Click the Run button** (▶️) in Android Studio
4. **Select your device** from the list
5. The app will install and launch automatically

## Troubleshooting

### "Gradle sync failed"
- Go to **File → Invalidate Caches / Restart**
- Click **Invalidate and Restart**

### "Cannot resolve symbol" errors
- Make sure Gradle sync completed successfully
- Try **Build → Clean Project**, then **Build → Rebuild Project**

### Still getting Java 25 errors
- Check that you selected the correct JDK in Gradle settings
- Restart Android Studio after changing JDK
- Delete `.gradle` folder in project and sync again

## Success!

When the build succeeds, you'll see:
```
BUILD SUCCESSFUL in Xs
```

Then you can run the app on your phone and start taking secure, encrypted notes!
