package bg.unwe.java.ui.awt;

import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

// An AWT GUI program inherits from the top-level container java.awt.Frame
public class KeyEventDemo extends Frame {

    private TextField tfInput;  // Single-line TextField to receive tfInput key
    private TextArea taDisplay; // Multi-line TextArea to taDisplay result

    // Constructor to setup the GUI components and event handlers
    public KeyEventDemo() {
        setLayout(new FlowLayout()); // "super" frame sets to FlowLayout

        add(new Label("Enter Text: "));
        tfInput = new TextField(10);
        add(tfInput);
        taDisplay = new TextArea(5, 40); // 5 rows, 40 columns
        add(taDisplay);

        tfInput.addKeyListener(new MyKeyListener());
        // tfInput TextField (source) fires KeyEvent.
        // tfInput adds an anonymous instance of MyKeyListener
        // as a KeyEvent listener.

        addWindowListener(new MyWindowListener());
        // "super" Frame (source object) fires WindowEvent.
        // "super" Frame adds an anonymous instance of MyWindowListener
        // as a WindowEvent listener.

        setTitle("KeyEvent Demo"); // "super" Frame sets title
        setSize(400, 200);         // "super" Frame sets initial size
        setVisible(true);          // "super" Frame shows
    }

    // The entry main() method
    public static void main(String[] args) {
        new KeyEventDemo(); // Let the constructor do the job
    }

    // Define an inner class to handle KeyEvent
    private class MyKeyListener implements KeyListener {
        // Called back when a key has been typed (pressed and released)
        @Override
        public void keyTyped(KeyEvent evt) {
            taDisplay.append("You have typed " + evt.getKeyChar() + "\n");
        }

        // Not Used, but need to provide an empty body for compilation
        @Override
        public void keyPressed(KeyEvent evt) {
        }

        @Override
        public void keyReleased(KeyEvent evt) {
        }
    }

    // Define an inner class to handle WindowEvent of this Frame
    private class MyWindowListener implements WindowListener {
        // Called back upon clicking close-window button
        @Override
        public void windowClosing(WindowEvent evt) {
            System.exit(0); // Terminate the program
        }

        // Not Used, BUT need to provide an empty body to compile.
        @Override
        public void windowOpened(WindowEvent evt) {
        }

        @Override
        public void windowClosed(WindowEvent evt) {
        }

        // For Debugging
        @Override
        public void windowIconified(WindowEvent evt) {
            System.out.println("Window Iconified");
        }

        @Override
        public void windowDeiconified(WindowEvent evt) {
            System.out.println("Window Deiconified");
        }

        @Override
        public void windowActivated(WindowEvent evt) {
            System.out.println("Window Activated");
        }

        @Override
        public void windowDeactivated(WindowEvent evt) {
            System.out.println("Window Deactivated");
        }
    }
}
