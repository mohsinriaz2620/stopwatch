# Mohsin's Stopwatch

This project is a desktop-based graphical stopwatch application built using Java and the Swing GUI toolkit. It provides a user-friendly and aesthetically pleasing interface to track elapsed time. 

## Key Features

* **Time Tracking:** It accurately tracks and displays elapsed time in an easy-to-read `hh:mm:ss` (hours:minutes:seconds) format.
* **Modern Interface:** The application features a custom dark theme with a prominent cyan-green digital time display, ensuring high visibility and a sleek look.
* **Core Controls:** The interface includes three intuitively styled, color-coded buttons:
  * **Start / Stop:** (Green) Toggles the timer to begin counting or pause the current time.
  * **Reset:** (Orange) Sets the timer back to zero (`00:00:00`) and stops it if it's currently running.
  * **Close:** (Red) Provides a clean way to safely exit the application.
* **Responsive Design:** The window is resizable, centered on launch, and has minimum dimension constraints to ensure the UI remains usable at smaller sizes.

## How it Works

Under the hood, the stopwatch uses a `javax.swing.Timer` that ticks every 10 milliseconds to continuously refresh the displayed time. To ensure precision and prevent timer drift, it leverages Java's `System.currentTimeMillis()` to calculate the exact elapsed time based on the system clock rather than relying solely on the timer ticks.

## How to Run

1. Make sure you have the Java Development Kit (JDK) installed on your system.
2. Compile the `MyStopwatch.java` file located in the `src` directory:
   ```bash
   javac src/MyStopwatch.java
   ```
3. Run the compiled Java class:
   ```bash
   java -cp src MyStopwatch
   ```
