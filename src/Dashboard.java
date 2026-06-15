import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    JLabel statusLabel;

    public Dashboard() {

        setTitle("AI Gesture Presentation Controller");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel title = new JLabel(
                "AI Gesture Presentation Controller",
                SwingConstants.CENTER
        );

        JButton startButton =
                new JButton("Start Gesture Controller");

        statusLabel =
                new JLabel("Status: Ready",
                        SwingConstants.CENTER);

        startButton.addActionListener(e -> {

            statusLabel.setText("Status: Running");

            PythonRunner.startPython();
        });

        panel.add(title);
        panel.add(startButton);
        panel.add(statusLabel);

        add(panel);

        setVisible(true);
    }
}