import java.awt.*;
import java.awt.event.*;

public class Testawt {
    Testawt() {
        Frame fm = new Frame("AWT Frame"); // Creating a frame
        Label lb = new Label("Welcome to Java graphics", Label.CENTER);
        lb.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        lb.setBackground(new Color(245, 247, 250));
        lb.setForeground(new Color(31, 41, 55));
        fm.add(lb); // adding label to the frame

        // Added: lets the window's close button work
        fm.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        fm.setSize(360, 240); // setting frame size
        fm.setLocationRelativeTo(null); // centre of the screen
        fm.setVisible(true);
    }

    public static void main(String args[]) {
        new Testawt();
    }
}
