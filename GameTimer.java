import javax.swing.*;
import java.awt.*;

public class GameTimer {

    private int seconds = 0;

    private final JLabel label;
    private final Timer timer;

    public GameTimer() {

        label = new JLabel("00:00");

        label.setFont(
            new Font("Segoe UI", Font.BOLD, 23)
        );

        label.setForeground(
            new Color(96, 165, 250)
        );

        timer = new Timer(1000, e -> {
            seconds++;
            updateLabel();
        });
    }

    private void updateLabel() {

        int minutes = seconds / 60;
        int remaining = seconds % 60;

        label.setText(
            String.format("%02d:%02d", minutes, remaining)
        );
    }

    public void start() {
        timer.start();
    }

    public void pause() {
        timer.stop();
    }

    public void reset() {
        seconds = 0;
        updateLabel();
    }

    public int getSeconds() {
        return seconds;
    }

    public JLabel getLabel() {
        return label;
    }
}
