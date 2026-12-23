package bg.unwe.java.database;

// Using 'Connection', 'Statement' and 'ResultSet' classes in java.sql package
import java.sql.*;

public class JdbcSelectTest {
    public static void main(String[] args) {
        try (
            // Step 1: Allocate a database 'Connection' object
            // TODO: replace serveraddress, somedb, sa and somepassword
            Connection conn = DriverManager
                    .getConnection(
                    "jdbc:sqlserver://serveraddress;"
                    + "DatabaseName=somedb;encrypt=true;"
                    + "trustServerCertificate=true;user=sa;password=somepassword");

            // Step 2: Construct a 'Statement' object
            // called 'stmt' inside the Connection created
            Statement stmt = conn.createStatement();) {

            // Step 3: Write a SQL query string. Execute the SQL query via the 'Statement'.
            // The query result is returned in a 'ResultSet' object called 'rset'.
            String strSelect = "select title, price, qty from books";

            // Echo For debugging
            System.out.println("The SQL statement is: " + strSelect + "\n");

            ResultSet rset = stmt.executeQuery(strSelect);

            // Step 4: Process the 'ResultSet' by scrolling the cursor forward via next().
            // For each row, retrieve the contents of the cells with getXxx(columnName).
            System.out.println("The records selected are:");
            int rowCount = 0;
            // Row-cursor initially positioned before the first row of the 'ResultSet'.
            // rset.next() inside the whole-loop repeatedly moves the cursor to the next row.
            // It returns false if no more rows.
            while (rset.next()) { // Repeatedly process each row
                // retrieve a 'String'-cell in the row
                String title = rset.getString("title");
                // retrieve a 'double'-cell in the row
                double price = rset.getDouble("price");
                // retrieve a 'int'-cell in the row
                int qty = rset.getInt("qty");
                System.out.println(title + ", " + price + ", " + qty);
                rowCount++;
            }
            System.out.println("Total number of records = " + rowCount);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        // Step 5: Close conn and stmt - Done automatically by try-with-resources
    }
}
