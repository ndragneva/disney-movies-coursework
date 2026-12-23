package bg.unwe.java.coursework;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

/**
 * Coursework: a Swing + JDBC application for a catalogue of Disney movies.
 * Based on the SampleCoursework template (Task UI 6).
 * Shows, adds and deletes records from the "movies" table.
 */
public class DisneyMoviesApp {
    JScrollPane scrollPane;
    JTable table;

    // ===== Student details (shown in the window title and in Help -> About) =====
    static final String STUDENT_NAME = "Your Full Name";
    static final String STUDENT_ID = "Your Student ID";
    static final String PROJECT_TOPIC = "Disney Movies Catalogue";

    String connectionUrl =
            "jdbc:sqlserver://localhost:1433;"
            + "DatabaseName=disneymovies;encrypt=true;"
            + "trustServerCertificate=true;user=sa;password=YOUR_SA_PASSWORD";

    public JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu;
        JMenuItem menuItem;

        // Build the first menu.
        menu = new JMenu("File");
        menu.setMnemonic(KeyEvent.VK_F);

        menuItem = new JMenuItem("Exit", KeyEvent.VK_X);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        // Build the second menu.
        menu = new JMenu("Movies");
        menu.setMnemonic(KeyEvent.VK_M);

        menuItem = new JMenuItem("Add movie", KeyEvent.VK_A);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNew();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Delete selected movie", KeyEvent.VK_D);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRow();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Refresh table", KeyEvent.VK_R);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        // Build the third menu.
        menu = new JMenu("Help");
        menu.setMnemonic(KeyEvent.VK_H);

        menuItem = new JMenuItem("About", KeyEvent.VK_A);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAbout();
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        return menuBar;
    }

    public Container createContentPane() {
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setOpaque(true);

        // Create the table (with an empty model first, so the window
        // still opens if the database cannot be reached).
        table = new JTable(emptyModel());
        table.setPreferredScrollableViewportSize(new Dimension(700, 250));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true); // click a column header to sort
        scrollPane = new JScrollPane(table);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        // Load the data from the database.
        refreshTable();

        return contentPane;
    }

    /** Column names shown in the table. */
    private Vector<String> columnNames() {
        Vector<String> columnNames = new Vector<>();
        columnNames.add("ID");
        columnNames.add("Title");
        columnNames.add("Director");
        columnNames.add("Year");
        columnNames.add("Studio");
        return columnNames;
    }

    private TableModel emptyModel() {
        return new DefaultTableModel(new Vector<Vector<String>>(), columnNames());
    }

    /**
     * Read all movies from the database.
     */
    private TableModel selectData() {
        try (
                // Step 1: Construct a database 'Connection' object called 'conn'
                Connection conn = DriverManager.getConnection(connectionUrl);
                // Step 2: Construct a 'Statement' object called 'stmt'
                Statement stmt = conn.createStatement();) {
            // Step 3: Execute the SQL query. The result is returned in 'rset'.
            String strSelect = "select * from movies order by release_year, id";
            ResultSet rset = stmt.executeQuery(strSelect);

            Vector<Vector<String>> data = new Vector<>();

            // Step 4: Process the 'ResultSet' row by row.
            while (rset.next()) {
                Vector<String> currentRow = new Vector<>();
                currentRow.add(rset.getInt("id") + "");
                currentRow.add(rset.getString("title"));
                currentRow.add(rset.getString("director"));
                currentRow.add(rset.getInt("release_year") + "");
                currentRow.add(rset.getString("studio"));
                data.add(currentRow);
            }

            return new DefaultTableModel(data, columnNames()) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // edits would not be saved, so turn them off
                }
            };

        } catch (SQLException ex) {
            showError("Could not load movies", ex);
        }
        // Step 5: Close conn and stmt - Done automatically by try-with-resources

        return null;
    }

    /**
     * Reload the table from the database.
     */
    private void refreshTable() {
        TableModel model = selectData();
        if (model != null) {
            table.setModel(model);
        }
    }

    /**
     * Window for adding a new movie.
     */
    private void createNew() {
        JFrame frame = new JFrame("Add movie");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel contentPane = new JPanel(new GridLayout(6, 2, 5, 5));
        contentPane.add(new JLabel("ID"));
        JTextField tfId = new JTextField(5);
        contentPane.add(tfId);
        contentPane.add(new JLabel("Title"));
        JTextField tfTitle = new JTextField(25);
        contentPane.add(tfTitle);
        contentPane.add(new JLabel("Director"));
        JTextField tfDirector = new JTextField(25);
        contentPane.add(tfDirector);
        contentPane.add(new JLabel("Year"));
        JTextField tfYear = new JTextField(5);
        contentPane.add(tfYear);
        contentPane.add(new JLabel("Studio"));
        JTextField tfStudio = new JTextField("Walt Disney Animation Studios", 25);
        contentPane.add(tfStudio);

        JButton bInsert = new JButton("Add");
        bInsert.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tfTitle.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a title.");
                    return;
                }
                int id;
                int year;
                try {
                    id = Integer.parseInt(tfId.getText().trim());
                    year = Integer.parseInt(tfYear.getText().trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "ID and Year must be whole numbers.");
                    return;
                }
                if (insertData(id, tfTitle.getText().trim(), tfDirector.getText().trim(),
                        year, tfStudio.getText().trim())) {
                    frame.dispose();
                    refreshTable();
                }
            }
        });
        contentPane.add(new JLabel());
        contentPane.add(bInsert);
        frame.add(contentPane);

        frame.pack();
        frame.setLocationRelativeTo(scrollPane);
        frame.setVisible(true);
    }

    /**
     * Delete the selected movie.
     */
    private void deleteRow() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(scrollPane, "Select a movie in the table first.");
            return;
        }
        // The table can be sorted, so convert the on-screen row to the model row.
        int row = table.convertRowIndexToModel(viewRow);
        int id = Integer.parseInt(table.getModel().getValueAt(row, 0).toString());
        String title = table.getModel().getValueAt(row, 1).toString();

        int answer = JOptionPane.showConfirmDialog(scrollPane,
                "Delete \"" + title + "\"?", "Delete movie", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try (
                Connection conn = DriverManager.getConnection(connectionUrl);
                PreparedStatement pstmt = conn.prepareStatement("delete from movies where id=?");) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException ex) {
            showError("Could not delete movie", ex);
        }
        refreshTable();
    }

    /**
     * Insert a new movie.
     */
    private boolean insertData(int id, String title, String director, int year, String studio) {
        String sqlInsert = "insert into movies (id, title, director, release_year, studio)"
                + " values (?, ?, ?, ?, ?)";
        try (
                Connection conn = DriverManager.getConnection(connectionUrl);
                PreparedStatement pstmt = conn.prepareStatement(sqlInsert);) {
            pstmt.setInt(1, id);
            pstmt.setString(2, title);
            pstmt.setString(3, director);
            pstmt.setInt(4, year);
            pstmt.setString(5, studio);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException ex) {
            showError("Could not add movie", ex);
        }
        return false;
    }

    /**
     * Show the About dialog with the student's details.
     */
    private void showAbout() {
        JOptionPane.showMessageDialog(scrollPane,
                "Project topic: " + PROJECT_TOPIC + "\n"
                + "Student: " + STUDENT_NAME + "\n"
                + "Student ID: " + STUDENT_ID + "\n\n"
                + "Java Swing + JDBC application for managing\n"
                + "a catalogue of Disney movies in SQL Server.",
                "About", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Show a database error without revealing the password from the connection string.
     */
    private void showError(String what, SQLException ex) {
        String msg = ex.getMessage();
        if (msg != null && msg.startsWith("No suitable driver")) {
            msg = "The SQL Server JDBC driver is missing.\n"
                    + "Put mssql-jdbc-12.6.1.jre11.jar into the lib folder.";
        } else if (msg != null) {
            msg = msg.replaceAll("(?i)password=[^;\"]*", "password=*****");
        }
        JOptionPane.showMessageDialog(scrollPane, what + ":\n" + msg);
    }

    /**
     * Create the GUI and show it. For thread safety,
     * this method should be invoked from the event-dispatching thread.
     */
    private static void createAndShowGUI() {
        JFrame frame = new JFrame(PROJECT_TOPIC + " – " + STUDENT_NAME + " (" + STUDENT_ID + ")");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DisneyMoviesApp app = new DisneyMoviesApp();
        frame.setJMenuBar(app.createMenuBar());
        frame.setContentPane(app.createContentPane());

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
