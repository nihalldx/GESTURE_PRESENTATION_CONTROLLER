## Smart Presentation Controller Using Hand Gesture Recognition System

A Java-based presentation controller that enables users to navigate and control PowerPoint presentations using real-time hand gestures captured through a webcam.

The project combines Java Swing for the graphical user interface with Python, OpenCV, and MediaPipe for gesture recognition, providing a touch-free and interactive presentation experience.

## Features

* Five Fingers → Next Slide
* Three Fingers → Previous Slide
* Closed Fist → Enter Full-Screen Presentation Mode
* Two Fingers → Exit Full-Screen Mode
* One Finger → Virtual Pointer Control

## Project Architecture

```text
Java Swing Dashboard
        │
        ▼
   Action Listener
        │
        ▼
   PythonRunner.java
        │
        ▼
   gesture_ai.py
        │
        ▼
OpenCV + MediaPipe
        │
        ▼
Gesture Recognition
        │
        ▼
PyAutoGUI Commands
        │
        ▼
Microsoft PowerPoint
```

## Technologies Used

| Component            | Technology           |
| -------------------- | -------------------- |
| Programming Language | Java 21, Python 3.11 |
| GUI Framework        | Java Swing           |
| Computer Vision      | OpenCV               |
| Hand Tracking        | MediaPipe            |
| Presentation Control | PyAutoGUI            |
| IDE                  | Visual Studio Code   |
| Build Tool           | JDK 21               |
| Operating System     | Windows 10/11        |

## Project Structure

```text
GESTURE_PRESENTATION_CONTROLLER/
│
├── src/
│   ├── Launcher.java
│   ├── Dashboard.java
│   ├── PythonRunner.java
│   ├── GestureDetector.java
│   └── Main.java
│
├── gesture_ai.py
├── lib/
├── assets/
└── README.md
```

## Java Modules

### Launcher.java

* Entry point of the application
* Launches the Java Swing dashboard

### Dashboard.java

* Creates the graphical user interface
* Handles user interactions and button events

### PythonRunner.java

* Executes the Python gesture recognition script using ProcessBuilder

### GestureDetector.java

* Contains gesture detection logic and OpenCV integration

## How It Works

1. Launch the application using `Launcher.java`.
2. The Java Swing dashboard appears.
3. Click **Start Gesture Controller**.
4. Java executes the Python gesture recognition module.
5. The webcam captures hand movements in real time.
6. MediaPipe detects hand landmarks and finger positions.
7. The system identifies gestures and maps them to presentation actions.
8. PyAutoGUI sends keyboard and mouse commands to Microsoft PowerPoint.

## Installation and Setup

### Prerequisites

* Java JDK 21 or above
* Python 3.11 or above
* Visual Studio Code
* Microsoft PowerPoint
* Webcam

### Install Python Dependencies

```bash
pip install opencv-python mediapipe pyautogui
```

### Run the Project

1. Clone the repository:

```bash
git clone https://github.com/nihaldx/GESTURE_PRESENTATION_CONTROLLER.git
```

2. Open the project in Visual Studio Code.
3. Ensure Python and Java are configured correctly.
4. Run `Launcher.java`.
5. Click **Start Gesture Controller**.
6. Open a PowerPoint presentation and use hand gestures to control it.

## Screenshots

Create a folder named `screenshots` and add:

```text
screenshots/
├── java_dashboard.png
├── gesture_controller.png
├── next_slide.png
├── previous_slide.png
├── full_screen.png
└── powerpoint_demo.png
```

## Java Concepts Demonstrated

* Object-Oriented Programming (OOP)
* Java Swing GUI Development
* Event Handling using ActionListener
* Process Management using ProcessBuilder
* Exception Handling
* Java-Python Integration

## Advantages

* Touch-free presentation control
* No external presentation remote required
* Improves presenter mobility
* Low-cost solution using a standard webcam
* Enhances audience engagement
* Easy to install and use

## Future Enhancements

* Improve gesture accuracy using AI models
* Support custom gestures
* Enable multi-hand gesture recognition
* Integrate with Zoom, Google Meet, and Microsoft Teams
* Add voice command support

## Author

**Nihal V K**

Master of Computer Applications (MCA)
Presidency University, Bengaluru

## License

This project is developed for academic and educational purposes.
