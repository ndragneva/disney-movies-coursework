package bg.unwe.java.ui.awt;

import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

// An AWT GUI program inherits from the top-level container java.awt.Frame
public class MouseMotionDemo extends Frame {

    // To display the (x, y) of the mouse-clicked
    private TextField tfMouseClickX;
    private TextField tfMouseClickY;
    // To display the (x, y) of the current mouse-pointer position
    private TextField tfMousePositionX;
    private TextField tfMousePositionY;

    // Constructor to setup the GUI components and event handlers
    public MouseMotionDemo() {
        setLayout(new FlowLayout()); // "super" frame sets to FlowLayout

        add(new Label("X-Click: "));
        tfMouseClickX = new TextField(10);
        tfMouseClickX.setEditable(false);
        add(tfMouseClickX);
        add(new Label("Y-Click: "));
        tfMouseClickY = new TextField(10);
        tfMouseClickY.setEditable(false);
        add(tfMouseClickY);

        add(new Label("X-Position: "));
        tfMousePositionX = new TextField(10);
        tfMousePositionX.setEditable(false);
        add(tfMousePositionX);
        add(new Label("Y-Position: "));
        tfMousePositionY = new TextField(10);
        tfMousePositionY.setEditable(false);
        add(tfMousePositionY);

        MyMouseListener listener = new MyMouseListener();
        addMouseListener(listener);
        addMouseMotionListener(listener);
        // "super" frame (source) fires MouseEvent.
        // "super" frame adds an instance of MyMouseListener
        // as MouseListener and MouseMotionListener.

        addWindowListener(new MyWindowListener());
        // "super" Frame (source object) fires WindowEvent.
        // "super" Frame adds an anonymous instance of MyWindowListener
        // as a WindowEvent listener.

        setTitle("MouseMotion Demo"); // "super" Frame sets title
        setSize(400, 120);            // "super" Frame sets initial size
        setVisible(true);             // "super" Frame shows
    }

    // The entry main() method
    public static void main(String[] args) {
        new MouseMotionDemo(); // Let the constructor do the job
    }

    // Define an inner class as both the MouseListener and MouseMotionListener
    // A Java class can extend one superclass but implement many interfaces
    private class MyMouseListener implements MouseListener, MouseMotionListener {
        /* MouseListener handlers */
        // Called back when a mouse-button has been clicked
        @Override
        public void mouseClicked(MouseEvent evt) {
            tfMouseClickX.setText(evt.getX() + "");
            tfMouseClickY.setText(evt.getY() + "");
        }

        // Not Used, but need to provide an empty body for compilation
        @Override
        public void mousePressed(MouseEvent evt) {
        }

        @Override
        public void mouseReleased(MouseEvent evt) {
        }

        @Override
        public void mouseEntered(MouseEvent evt) {
        }

        @Override
        public void mouseExited(MouseEvent evt) {
        }

        /* MouseMotionEvent handlers */
        // Called back when the mouse-pointer has been moved
        @Override
        public void mouseMoved(MouseEvent evt) {
            tfMousePositionX.setText(evt.getX() + "");
            tfMousePositionY.setText(evt.getY() + "");
        }

        // Not Used, but need to provide an empty body for compilation
        @Override
        public void mouseDragged(MouseEvent evt) {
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
