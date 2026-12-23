# Disney Movies

A desktop application in Java for managing a catalogue of Disney animated movies.
It is built with **Swing** for the user interface and **JDBC** for working with a **Microsoft SQL Server** database.

**Author:** Nevena Dragneva, student ID 24180138  
**Project topic:** Disney Movies Catalogue

## Features

- Shows all movies in a table: ID, title, director, release year and studio
- Sorts the table by any column (click a column header)
- **Add movie** – a form for entering a new movie
- **Delete selected movie** – with a confirmation dialog
- **Refresh table** – reloads the data from the database
- **Help → About** – shows the project topic, the student's name and student ID (also shown in the window title)
- Clear messages for wrong input (empty title, non-numeric ID or year) and for database errors

## Technologies

- Java 17+ with Swing (`JFrame`, `JTable`, `JMenuBar`, `JOptionPane`)
- JDBC with `PreparedStatement` for inserting and deleting records
- Microsoft SQL Server (Express edition) and the Microsoft JDBC Driver for SQL Server

## Database

Database `disneymovies`, table `movies`:

| Column | Type | Notes |
|---|---|---|
| `id` | int | primary key |
| `title` | varchar(50) | required |
| `director` | varchar(50) | |
| `release_year` | int | |
| `studio` | varchar(50) | |

The script `sql/disney_movies.sql` creates the database and the table and adds 15 sample movies,
from *Snow White and the Seven Dwarfs* (1937) to *Encanto* (2021).

## How to run

1. **SQL Server:** SQL Server Express must be running, with TCP/IP enabled on port 1433
   and SQL Server authentication allowed for the `sa` login.
2. **Database:** open `sql/disney_movies.sql` in SQL Server Management Studio and run it (F5).
3. **Driver:** the JDBC driver `mssql-jdbc-13.6.3.jre11.jar` is in the `lib` folder.
   In VS Code, add it under **Java Projects → Referenced Libraries** if it is not picked up automatically.
4. **Connection:** in `DisneyMoviesApp.java`, replace `YOUR_SA_PASSWORD` in `connectionUrl`
   with the password of the `sa` login:
   ```java
   "jdbc:sqlserver://localhost:1433;"
   + "DatabaseName=disneymovies;encrypt=true;"
   + "trustServerCertificate=true;user=sa;password=YOUR_SA_PASSWORD"
   ```
5. **Run:** open the project folder in VS Code, open
   `src/bg/unwe/java/coursework/DisneyMoviesApp.java` and click **Run** above `main`.

## Files

| File | Purpose |
|---|---|
| `src/bg/unwe/java/coursework/DisneyMoviesApp.java` | The application |
| `sql/disney_movies.sql` | Creates the database, the table and the sample data |
| `lib/mssql-jdbc-13.6.3.jre11.jar` | Microsoft JDBC Driver for SQL Server |
