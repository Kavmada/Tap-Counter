# 📖 TapCounter – Extended Documentation
## 📑 Table of Contents

1. [Project Overview](#1-project-overview)
2. [Requirements](#2-requirements)
3. [Technology Stack](#3-technology-stack)
4. [Project Architecture](#4-project-architecture)
5. [UI/UX Design](#5-uiux-design)
6. [Implementation Details](#6-implementation-details)
7. [Core Functionality](#7-core-functionality)
8. [Animation Implementation](#8-animation-implementation)
9. [Testing and Results](#9-testing-and-results)
10. [Challenges and Solutions](#10-challenges-and-solutions)
11. [Future Improvements](#11-future-improvements)
12. [Installation and Setup Guide](#12-installation-and-setup-guide)
13. [Project Structure](#13-project-structure)
14. [References and Resources](#14-references-and-resources)
15. [Project Information](#project-information)
---

## 1. Project Overview

TapCounter is a lightweight Android application developed using Java and XML in Android Studio. It allows users to increment a numerical counter by tapping the screen.

Each detected tap triggers a circular pulse animation at the touch position, providing visual feedback. A Reset button allows users to return the counter to zero.

**Project Objectives**
- Demonstrate Android development using Java and XML.
- Implement touch-based interaction.
- Update UI components dynamically.
- Apply animations using Android's property animation framework.
- Develop a simple and consistent user interface.

## 2. Requirements

### Functional Requirements

- Display a counter initially set to zero.
- Increment the counter when the screen receives a touch.
- Update the counter display immediately.
- Show a pulse animation at the touch position.
- Reset the counter to zero using the Reset button.

### Non-Functional Requirements

- Provide a simple and user-friendly interface.
- Maintain smooth animations and responsive interactions.
- Ensure readable text and sufficient colour contrast.
- Maintain organised and reusable resources.
- Support devices compatible with the configured minimum Android SDK.

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application logic and event handling |
| XML | Layouts, colours, themes and drawable resources |
| Android Studio | Development environment |
| Android SDK | Android application development |
| Material Design 3 | Application theme foundation |
| AndroidX AppCompat | Activity compatibility |
| AndroidX Core | Edge-to-edge and window inset support |
| Gradle | Build automation and dependency management |

## 4. Project Architecture

TapCounter follows a simple activity-based architecture.

The main application logic is contained in `MainActivity.java`, while the user interface and visual resources are defined separately using XML.

### Main Components

| Component | Responsibility |
|---|---|
| `MainActivity` | Controls application behaviour |
| `FrameLayout` | Root container for touch detection and pulse views |
| `LinearLayout` | Arranges the title and counter vertically |
| `TextView` | Displays the title, counter and attribution |
| `Button` | Provides the reset functionality |
| Pulse `View` | Displays the animated touch effect |

### Application Flow

1. `MainActivity` is launched.
2. The interface is loaded using `activity_main.xml`.
3. The counter is initialised to zero.
4. The user touches an area handled by the root layout.
5. The counter increases and a pulse animation is created.
6. The Reset button restores the counter to zero.

### Activity Lifecycle

`MainActivity` extends `AppCompatActivity` and uses the `onCreate()` lifecycle method to initialise the application.

The `super.onCreate(savedInstanceState)` call allows the parent activity to perform its lifecycle initialisation before the application sets up its interface and functionality.

## 5. UI/UX Design

The application uses a minimal dark interface with green accents.

### Design Elements

- Dark background for visual contrast.
- Large green counter as the primary visual element.
- Bold application title.
- Reset button positioned at the top-right.
- Circular pulse animation for touch feedback.
- Copyright and developer attribution at the bottom.

### Colour Palette

| Colour | Hex Value | Usage |
|---|---|---|
| Background | `#001212` | Main background |
| Primary | `#4ADE80` | Counter and button |
| Primary Text | `#FFFFFF` | Main text |
| Secondary Text | `#A7C4B5` | Footer attribution |

The interface uses a straightforward layout to keep the counter as the main focus.

## 6. Implementation Details

### MainActivity.java

`MainActivity.java` contains the main application logic, including counter management, touch detection, reset functionality and pulse animation creation.

**Main variables:**

```java
int count = 0;

FrameLayout mainLayout;
TextView tvCounter;
Button btnReset;
```

- `count` stores the current counter value.
- `mainLayout` references the root layout.
- `tvCounter` references the counter display.
- `btnReset` references the Reset button.

### View Initialisation

The `findViewById()` method connects Java variables to their corresponding XML components.

```java
mainLayout = findViewById(R.id.mainLayout);
tvCounter = findViewById(R.id.tvCounter);
btnReset = findViewById(R.id.btnReset);
```

### Layout Implementation

`activity_main.xml` defines the application interface.

The root `FrameLayout` allows views to be positioned independently and supports dynamically adding pulse animations.

A vertical `LinearLayout` centres the application title and counter. The Reset button and attribution TextView are positioned separately using `layout_gravity`.

### Resource Management

The application separates visual resources into XML files:

- `colors.xml` defines reusable colour values.
- `themes.xml` defines the Material 3 theme and system bar appearance.
- `pulse_circle.xml` defines the circular animation drawable.
- `activity_main.xml` defines the main interface.

### Edge-to-Edge Display

The application uses AndroidX APIs to support edge-to-edge display.

`WindowCompat.setDecorFitsSystemWindows()` allows application content to extend behind system bars.

The status bar is made transparent using:

```java
getWindow().setStatusBarColor(Color.TRANSPARENT);
```

`WindowInsetsControllerCompat` configures the status bar icons to appear light against the dark background.

`ViewCompat.setOnApplyWindowInsetsListener()` retrieves system bar insets and applies the appropriate padding to the root layout.

This keeps interface elements clear of system bars while allowing the background to extend behind them.

## 7. Core Functionality

### Counter Incrementing

The counter increases by one when an `ACTION_DOWN` event is detected.

```java
count++;
tvCounter.setText(String.valueOf(count));
```

`String.valueOf()` converts the integer into a string that can be displayed by the `TextView`.

### Touch Detection

The application uses `OnTouchListener` to detect touch interactions.

```java
mainLayout.setOnTouchListener(
    new View.OnTouchListener() {
        @Override
        public boolean onTouch(View v, MotionEvent event) {

            if (event.getAction() == MotionEvent.ACTION_DOWN) {

                count++;
                tvCounter.setText(String.valueOf(count));

                createPulse(event.getX(), event.getY());
            }

            return true;
        }
    }
);
```

**Android concepts demonstrated:**

- `MotionEvent`: Represents a touch interaction.
- `ACTION_DOWN`: Identifies the beginning of a touch.
- `getX()` and `getY()`: Retrieve touch coordinates relative to the receiving view.
- `OnTouchListener`: Handles touch events.

Returning `true` indicates that the event has been handled.

The root touch listener handles touches delivered to the `FrameLayout`. Interactive child views, such as the Reset button, handle their own touch interactions.

### Reset Functionality

The Reset button uses `setOnClickListener()` to detect clicks.

```java
btnReset.setOnClickListener(
    new View.OnClickListener() {
        @Override
        public void onClick(View v) {

            count = 0;
            tvCounter.setText(String.valueOf(count));
        }
    }
);
```

Selecting Reset changes the counter value to zero and updates the display.

## 8. Animation Implementation

TapCounter uses Android's property animation framework to create a pulse effect at the user's touch position.

### Creating the Pulse View

The `createPulse(float x, float y)` method creates a new `View` dynamically.

```java
View pulse = new View(this);
pulse.setBackgroundResource(R.drawable.pulse_circle);
```

The drawable resource provides the circular appearance.

### Pulse Drawable

The `pulse_circle.xml` resource defines an oval shape with a semi-transparent white fill and white border.

```xml
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="oval">

    <solid android:color="#55FFFFFF" />

    <stroke
        android:width="2dp"
        android:color="#FFFFFFFF" />

</shape>
```

- `shape="oval"` creates a circular shape when used with equal width and height.
- `solid` defines the semi-transparent white fill.
- `stroke` creates a white border with a width of 2dp.

### Positioning the Pulse

A `FrameLayout.LayoutParams` object defines the pulse view's size and position.

The touch coordinates are used to position the pulse around the point where the user touched the screen.

The code also accounts for the root layout's padding when calculating the margins.

### ObjectAnimator

Three `ObjectAnimator` objects control the pulse animation.

| Animator | Property | Animation |
|---|---|---|
| `scaleX` | Horizontal scale | 0.1 → 2.5 |
| `scaleY` | Vertical scale | 0.1 → 2.5 |
| `fade` | Alpha | 1.0 → 0.0 |

The scale animations expand the circle, while the alpha animation gradually makes it transparent.

### AnimatorSet

`AnimatorSet` combines the three animations so they run simultaneously.

```java
AnimatorSet animatorSet = new AnimatorSet();

animatorSet.playTogether(scaleX, scaleY, fade);

animatorSet.setDuration(500);
animatorSet.setInterpolator(
    new DecelerateInterpolator()
);
```

The animation lasts 500 milliseconds.

`DecelerateInterpolator` causes the animation to slow down towards its completion.

### Animation Listener

`AnimatorListenerAdapter` detects when the animation finishes.

```java
animatorSet.addListener(
    new AnimatorListenerAdapter() {
        @Override
        public void onAnimationEnd(Animator animation) {
            mainLayout.removeView(pulse);
        }
    }
);
```

Removing the completed pulse view prevents unnecessary views from accumulating in the layout.

## 9. Testing and Results

The following test cases can be used to verify the application's functionality.

| Test Case | Action | Expected Result |
|---|---|---|
| Initialisation | Launch application | Counter displays 0 |
| Single increment | Touch the screen once | Counter displays 1 |
| Multiple increments | Touch five times | Counter displays 5 |
| Pulse animation | Touch different positions | Pulse appears at each detected touch position |
| Reset | Select Reset | Counter returns to 0 |
| Repeated reset | Select Reset again | Counter remains at 0 |
| System bars | Launch application | Edge-to-edge display works correctly |

**Testing Method:** Manual functional testing using an Android emulator or physical Android device.

Actual results should be recorded after executing each test case.

## 10. Challenges and Solutions

| Challenge | Solution |
|---|---|
| Detecting screen touches | Implemented `OnTouchListener` and `MotionEvent.ACTION_DOWN`. |
| Updating the counter | Used `TextView.setText()` after changing the counter value. |
| Positioning the pulse | Used touch coordinates and root layout padding. |
| Synchronising animations | Combined animations using `AnimatorSet.playTogether()`. |
| Removing completed animations | Used `AnimatorListenerAdapter.onAnimationEnd()`. |
| Handling system bars | Implemented edge-to-edge display and window insets. |
| Maintaining consistent colours | Defined reusable colour resources in `colors.xml`. |

## 11. Future Improvements

Possible enhancements include:

- Save the counter value using SharedPreferences.
- Add haptic feedback when tapping.
- Introduce additional animation styles.
- Add optional sound effects.
- Introduce a counter history feature.
- Provide dark and light theme selection.
- Allow users to customise the increment value.

These are proposed enhancements and are not currently implemented.

## 12. Installation and Setup Guide

### Prerequisites

- Android Studio.
- A compatible JDK.
- Android SDK.
- Android emulator or physical Android device.

### Clone the Repository

```bash
https://github.com/Kavmada/Tap-Counter.git
```

### Open and Run

1. Open Android Studio.
2. Select **File → Open**.
3. Navigate to the cloned `TapCounter` project folder.
4. Wait for Gradle Sync to complete.
5. Select an emulator or connected Android device.
6. Click **Run** to launch the application.

## 13. Project Structure

The following is a simplified representation of the project structure.

```text
TapCounter/
│
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/com/koda/tapcounter/
│       │   │   └── MainActivity.java
│       │   │
│       │   ├── res/
│       │   │   ├── drawable/
│       │   │   │   └── pulse_circle.xml
│       │   │   ├── layout/
│       │   │   │   └── activity_main.xml
│       │   │   └── values/
│       │       ├── colors.xml
│       │       └── themes.xml
│       │
│       ├── androidTest/
│       └── test/
│
├── assets/
├── docs/
│   └── EXTENDED_DOCUMENTATION.md
├── screenshots/
│
├── gradle/
├── .gitignore
├── LICENSE
├── README.md
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

### Important Files

| File | Description |
|---|---|
| `MainActivity.java` | Main application logic |
| `activity_main.xml` | Main user interface |
| `pulse_circle.xml` | Circular pulse drawable |
| `colors.xml` | Application colour definitions |
| `themes.xml` | Material 3 theme configuration |
| `AndroidManifest.xml` | Application and activity configuration |
| `build.gradle.kts` | Gradle build configuration |
| `settings.gradle.kts` | Project and module configuration |
| `gradle.properties` | Gradle properties |
| `LICENSE` | Project ownership and usage terms |

## 14. References and Resources

The following official documentation provides additional information about the Android concepts used in this project.

1. **Android Developers – Activities**  
   https://developer.android.com/guide/components/activities/intro-activities

2. **Android Developers – Input Events**  
   https://developer.android.com/develop/ui/views/touch-and-input/input-events

3. **Android Developers – Property Animation**  
   https://developer.android.com/develop/ui/views/animations/prop-animation

4. **Android Developers – Layouts**  
   https://developer.android.com/develop/ui/views/layout/declaring-layout

5. **Android Developers – Edge-to-Edge**  
   https://developer.android.com/develop/ui/views/layout/edge-to-edge

6. **Android Developers – AndroidX AppCompat**  
   https://developer.android.com/jetpack/androidx/releases/appcompat

7. **Gradle Documentation**  
   https://docs.gradle.org/current/userguide/userguide.html

---

## Project Information

| Detail | Information |
|---|---|
| Project Name | TapCounter |
| Product Brand | Koda |
| Developer | Kavmada |
| Package Name | `com.koda.tapcounter` |
| Programming Language | Java |
| UI Technology | XML |
| License | [Proprietary License](../LICENSE) |
| Copyright | © 2026 Koda. All rights reserved. |

**All rights reserved.**

---