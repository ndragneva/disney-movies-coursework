package bg.unwe.java.database;

import java.sql.*; // Use classes in java.sql package

public class JdbcInsertTest {
    public static void main(String[] args) {
        try (
            // Step 1: Allocate a database 'Connection' object
            // TODO: replace serveraddress, somedb, sa and somepassword
            Connection conn = DriverManager
                    .getConnection(
                    "jdbc:sqlserver://serveraddress;"
                    + "DatabaseName=somedb;encrypt=true;"
                    + "trustServerCertificate=true;user=sa;password=somepassword");

            // Step 2: Allocate a 'Statement' object in the Connection
            Statement stmt = conn.createStatement();) {
            // Step 3 & 4: Execute a SQL INSERT|DELETE statement via executeUpdate(),
            // which returns an int indicating the number of rows affected.

            // DELETE records with id>=3000 and id<4000
            String sqlDelete = "delete from books where id >= 3000 and id < 4000";
            // Echo for debugging
            System.out.println("The SQL statement is: " + sqlDelete + "\n");
            int countDeleted = stmt.executeUpdate(sqlDelete);
            System.out.println(countDeleted + " records deleted.\n");

            // INSERT a record
            String sqlInsert = "insert into books values (3001, 'Book 1', "
                    + "'Author 1', 11.11, 11)";
            // Echo for debugging
            System.out.println("The SQL statement is: " + sqlInsert + "\n");
            int countInserted = stmt.executeUpdate(sqlInsert);
            System.out.println(countInserted + " records inserted.\n");

            // INSERT multiple records
            sqlInsert = "insert into books values "
                    + "(3002, 'Book 2', 'Author 2', 22.22, 22),"
                    + "(3003, 'Book 3', 'Author 3', 33.33, 33)";
            // Echo for debugging
            System.out.println("The SQL statement is: " + sqlInsert + "\n");
            countInserted = stmt.executeUpdate(sqlInsert);
            System.out.println(countInserted + " records inserted.\n");

            // INSERT a partial record
            sqlInsert = "insert into books (id, title, author) "
                    + "values (3004, 'Book 4', 'Author 4')";
            // Echo for debugging
            System.out.println("The SQL statement is: " + sqlInsert + "\n");
            countInserted = stmt.executeUpdate(sqlInsert);
            System.out.println(countInserted + " records inserted.\n");

            // Step 3 & 4: Issue a SELECT (via executeQuery()) to check the changes
            String strSelect = "select * from books";
            // Echo For debugging
            System.out.println("The SQL statement is: " + strSelect + "\n");
            ResultSet rset = stmt.executeQuery(strSelect);
            while (rset.next()) { // Move the cursor to the next row
                System.out.println(rset.getInt("id") + ", "
                        + rset.getString("author") + ", "
                        + rset.getString("title") + ", "
                        + rset.getDouble("price") + ", "
                        + rset.getInt("qty"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        // Step 5: Close conn and stmt - Done automatically by try-with-resources
    }
}
