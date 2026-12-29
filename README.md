# 🟢 TapCounter

A simple and interactive Android application that allows users to count screen taps with animated visual feedback.



---

## 📱 Application Overview

TapCounter is a beginner-friendly Android application that demonstrates fundamental Android development concepts, including
- **Touch event handling**
- **Event listeners** 
- **UI components** 
- **View animations** 
- **Layout positioning**

Users can tap anywhere on the main screen to increment the counter. Each tap triggers a circular pulse animation at the touch position, providing immediate visual feedback. The application also includes a reset button that allows users to return the counter to zero.

---

## ✨ Features

- **Tap Counting** – Increments the counter whenever the user taps the screen.
- **Real-Time Counter Display** – Immediately updates the displayed count after every tap.
- **Touch Detection** – Detects screen touch events using Android touch listeners.
- **Pulse Animation** – Displays an animated circular pulse at the location of each tap.
- **Smooth Animations** – Uses scaling, fading and deceleration effects for smooth visual feedback.
- **Reset Functionality** – Resets the counter to zero with a single button press.
- **Minimal Interface** – Provides a clean and distraction-free user experience.
- **Dark Green Theme** – Uses a dark green background with vibrant green accent colours.
- **Copyright Attribution** – Displays Koda copyright and developer attribution within the application.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application logic and event handling |
| XML | Designing the application interface |
| Android Studio | Android application development |
| Android SDK | Accessing Android platform functionality |
| AndroidX | Application activity and compatibility support |
| Android Animation API | Creating pulse and fade animations |
| Material Design 3 | Application theme and UI styling |
| Gradle | Project build and dependency management |

### Libraries and Dependencies

The application primarily uses Android framework and AndroidX components for its functionality.

---

## 📂 Project Structure

```text
TapCounter/
│
├── app/
│   ├── src/
│   │   ├── androidTest/
│   │   │   └── java/
│   │   │       └── com/koda/tapcounter/
│   │   │
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── koda/
│   │   │   │           └── tapcounter/
│   │   │   │               └── MainActivity.java
│   │   │   │
│   │   │   ├── keepRules/
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   │   └── pulse_circle.xml
│   │   │   │   │
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   │
│   │   │   │   ├── mipmap-anydpi-v26/
│   │   │   │   ├── mipmap-hdpi/
│   │   │   │   ├── mipmap-mdpi/
│   │   │   │   ├── mipmap-xhdpi/
│   │   │   │   ├── mipmap-xxhdpi/
│   │   │   │   ├── mipmap-xxxhdpi/
│   │   │   │   │
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   │
│   │   │   │   ├── values-night/
│   │   │   │   └── xml/
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   └── test/
│   │       └── java/
│   │           └── com/koda/tapcounter/
│   │
│   ├── build/
│   └── build.gradle.kts
│
├── assets/
├── screenshots/
│
├── gradle/
│   └── wrapper/
│
├── .gitignore
├── LICENSE
├── README.md
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

---

## 🎨 User Interface

The application features a minimal dark green interface with a vibrant green counter display, a green-accented reset button positioned at the top-right corner, and subtle copyright information at the bottom centre.


### Colour Palette

| Element | Colour | Hex Code |
|---|---|---|
| Background | Dark Green | `#10251E` |
| Primary Accent | Vibrant Green | `#4ADE80` |
| Primary Text | White | `#FFFFFF` |
| Secondary Text | Muted Green | `#A7C4B5` |

### Screenshots

| Main Screen | Counter Updated | Reset Functionality |
|---|---|---|
| ![Main Screen](screenshots/main_screen.png) | ![Counter Updated](screenshots/counter_updated.png) | ![Reset Functionality](screenshots/reset_functionality.png) |

---

## 📖 Extended Documentation

Want to explore the technical details behind TapCounter?

A separate extended documentation file is available, covering the application's implementation, architecture, Java code, XML resources, animations, and development process.

📚 [Read the Extended Documentation](docs/EXTENDED_DOCUMENTATION.md)

---

## ⚙️ Installation and Setup

Follow these steps to run the application on your computer.

### Prerequisites

- Android Studio
- Java Development Kit (JDK) compatible with the project configuration
- Android Emulator or a physical Android device

### Steps

1. Clone the repository:

   ```bash
   https://github.com/Kavmada/Tap-Counter.git
   ```

2. Open Android Studio.

3. Select **Open** and choose the cloned `TapCounter` project folder.

4. Allow Android Studio to synchronize the Gradle project and download the required dependencies.

5. Start an Android Emulator or connect an Android device with USB debugging enabled.

6. Click the **Run** button in Android Studio to build and launch the application.

---

## ▶️ How to Use

1. Launch the TapCounter application.
2. Tap anywhere on the main screen.
3. The counter increases by one.
4. A circular pulse animation appears at the location of your tap.
5. Continue tapping to increase the counter.
6. Press the **Reset** button to return the counter to zero.

### Example

**Initial State:**

```text
0
```

**After Five Taps:**

```text
5
```

**After Pressing Reset:**

```text
0
```

---

## 👨‍💻 Developer and Project Information

Developed as a personal Android development learning project under the Koda brand.

**Project Name:** TapCounter  
**Product Brand:** Koda  
**Developer:** Kavmada  
**Package Name:** `com.koda.tapcounter`  
**Platform:** Android  
**Programming Language:** Java  
**Interface Design:** XML

---

## 📄 License

This project is distributed under a proprietary software licence.

**Copyright © 2026 Koda. All rights reserved.**

Developed by Kavmada.

Refer to the [`LICENSE`](LICENSE) file in the project root directory for the full licence terms.