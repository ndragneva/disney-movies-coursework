package bg.unwe.java.ui.swing;

import java.awt.*;       // Using AWT layouts
import java.awt.event.*; // Using AWT event classes and listener interfaces
import javax.swing.*;    // Using Swing components and containers

// A Swing GUI application inherits from top-level container javax.swing.JFrame
// (Swing version of AWTAccumulator)
public class SwingAccumulator extends JFrame { // JFrame instead of Frame
    private JTextField tfInput;  // Declare input JTextField
    private JTextField tfOutput; // Declare output JTextField
    private int sum = 0;         // Accumulated sum, init to 0

    // Constructor to setup the GUI components and event handlers
    public SwingAccumulator() {
        // Retrieve the content-pane of the top-level container JFrame
        // All operations done on the content-pane
        Container cp = getContentPane();
        cp.setLayout(new GridLayout(2, 2, 5, 5)); // 2 rows, 2 columns

        cp.add(new JLabel("Enter an Integer: "));
        tfInput = new JTextField(10);
        cp.add(tfInput);

        cp.add(new JLabel("The Accumulated Sum is: "));
        tfOutput = new JTextField(10);
        tfOutput.setEditable(false); // read-only
        cp.add(tfOutput);

        // Allocate an anonymous instance of an anonymous inner class that
        // implements ActionListener as ActionEvent listener.
        // Hitting "enter" on tfInput invokes actionPerformed().
        tfInput.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                // Get the String entered into tfInput, convert to int
                int numberIn = Integer.parseInt(tfInput.getText());
                sum += numberIn;             // Accumulate numbers entered into sum
                tfInput.setText("");         // Clear input JTextField
                tfOutput.setText(sum + "");  // Display sum on the output JTextField
            }
        });

        // Exit program if close-window button clicked
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Swing Accumulator"); // "super" JFrame sets title
        setSize(350, 120);             // "super" JFrame sets initial size
        setVisible(true);              // "super" JFrame shows
    }

    // The entry main() method
    public static void main(String[] args) {
        // Run the GUI construction in the Event-Dispatching thread for thread-safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SwingAccumulator(); // Let the constructor do the job
            }
        });
    }
}
