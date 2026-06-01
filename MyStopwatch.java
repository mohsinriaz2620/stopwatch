import java.lang.*; // This import is actually not needed since java.lang is imported by default, but it's here for clarity.
import java.awt.*;  // For Window components
import java.awt.event.ActionEvent; // For handling button clicks
import java.awt.event.ActionListener; // For handling button interfaces
import javax.swing.*; // For JFrame, JButton, JLabel, Timer, etc.

public class MyStopwatch extends JFrame  /* This class is a type of JFrame,
                                        which means it is a window that can contain other components
                                        like buttons and labels. */
{

    // Class fields/attributes
    private JLabel timeLabel; // Displays the elapsed time
    private JButton startStopButton; // Start/Stop button
    private JButton resetButton; // Reset button
    private JButton closeButton; //close button

    private Timer timer; // Timer to update the stopwatch display
    private long startTime = 0L; // Time when the stopwatch was started
    private long elapsedTime = 0L; // Total elapsed time when stopped
    private boolean running = false; // checking if the stopwatch is currently running

    private final Font mainFont = new Font("Arial", Font.ITALIC, 50); // Main font for time display

    // Constructor: this runs when we create the stopwatch
    public MyStopwatch() 
    {
        initialize();         // Set up the Window and components  
    }

    private void initialize() //main setup method
     {

        // Basic window settings
        setTitle("My Stopwatch"); // Window title
        setSize(600, 400); // Initial size
        setMinimumSize(new Dimension(300, 250)); //Minimum size to prevent too small window
        setLocationRelativeTo(null);           // center on screen
        setResizable(true); // Allow resizing
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the application when the window is closed

        // Main container with dark background
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10)); // Using BorderLayout for easy placement
        mainPanel.setBackground(new Color(30, 30, 40)); // Dark background
        setContentPane(mainPanel);              // Set this panel as the content pane of the JFrame

        // Heading label
        JLabel headingLabel = new JLabel("Mohsin's Stopwatch", SwingConstants.CENTER); // Centered heading
        headingLabel.setFont(new Font("Arial", Font.BOLD, 28)); // Smaller font for heading
        headingLabel.setForeground(new Color(200, 200, 255)); // Light blue color for heading
        headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding
        mainPanel.add(headingLabel, BorderLayout.NORTH); // Place heading at the top

        // Time display (big and centered)
        timeLabel = new JLabel("00:00:00", SwingConstants.CENTER); // Initial time display
        timeLabel.setFont(mainFont);
        timeLabel.setForeground(new Color(0, 220, 180));     // cyan-green
        timeLabel.setOpaque(true); // To set background color
        timeLabel.setBackground(new Color(20, 20, 30)); //background for the timer
        timeLabel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));
        mainPanel.add(timeLabel, BorderLayout.CENTER); //the time display is in the centre

        // Buttons area
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));  // Centered buttons with spacing
        buttonPanel.setBackground(new Color(30, 30, 40));

        startStopButton = new JButton("Start");
        resetButton     = new JButton("Reset");
        closeButton     = new JButton("Close");

        styleButton(startStopButton, new Color(60, 180, 80));   // green
        styleButton(resetButton,     new Color(220, 140, 60));  // orange
        styleButton(closeButton,     new Color(180, 60, 60));   // red

        buttonPanel.add(startStopButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH); // Place buttons at the bottom

        // Timer updates every 10 ms to refresh the display
        timer = new Timer(10, new ActionListener()
         {
            @Override // This method is called every time the timer ticks 
            public void actionPerformed(ActionEvent e) // Update the time display
             {
                long now = System.currentTimeMillis(); // Current time in milliseconds
                long total = elapsedTime + (now - startTime); // Total elapsed time

                int hours   = (int) (total / 3600000);
                int minutes = (int) ((total / 60000) % 60);
                int seconds = (int) ((total / 1000) % 60);

                timeLabel.setText(String.format("%02d:%02d:%02d", hours, minutes, seconds));
            }
        });

        // Start Stop button
        startStopButton.addActionListener(new ActionListener()
         {
            @Override // This method is called when the Start/Stop button is clicked
            public void actionPerformed(ActionEvent e) 
            {
                if (!running) // If the stopwatch is not currently running, start it
                 {
                    running = true;
                    startStopButton.setText("Stop"); // Change button text to "Stop"
                    startTime = System.currentTimeMillis();
                    timer.start();
                } 
                else  // If the stopwatch is running, stop it
                {
                    running = false;
                    startStopButton.setText("Start");
                    elapsedTime += (System.currentTimeMillis() - startTime); // Update elapsed time
                    timer.stop();
                }
            }
        });

        // Reset button
        resetButton.addActionListener(new ActionListener()
         {
            @Override
            public void actionPerformed(ActionEvent e)
             {
                running = false; // Stop the stopwatch if it's running
                startStopButton.setText("Start");
                timer.stop();
                elapsedTime = 0L; // Reset elapsed time
                timeLabel.setText("00:00:00"); // Reset the time display to zero
            }
        });

        // Close button
        closeButton.addActionListener(new ActionListener()
         {
            @Override
            public void actionPerformed(ActionEvent e)
             {
                dispose(); // Close the window and exit the application
            }
        });
    }
private void styleButton(JButton button, Color bgColor)  // Helper method to apply consistent styling to buttons 
    { 
        button.setBackground(bgColor); 
        button.setForeground(Color.WHITE); // White text for contrast 
        button.setFocusPainted(false);  
        button.setBorder(BorderFactory.createEmptyBorder(12, 28, 12, 28)); // Padding for better appearance 
    } 
    public static void main(String[] args) // Main method to start the application
     {
        SwingUtilities.invokeLater(new Runnable() 
        {
            @Override
            public void run()
             {
                new MyStopwatch().setVisible(true); // Create an instance of MyStopwatch and make it visible
            }
        });
    }
}