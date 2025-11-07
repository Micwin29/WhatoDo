/******************************
 * Name: Michael Winstead
 * Date: 11/1/2025
 * Assignment: SDC330 Week 4 project
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:task_manager.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String createTableSQL = 
        "CREATE TABLE IF NOT EXISTS tasks (\n"
            + "   id INTEGER PRIMARY KEY AUTOINCREMENT\n"
            + "   ,title TEXT NOT NULL"
            + "   ,description TEXT"
            + "   ,due_date TEXT"
            + "   ,status TEXT);";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }
}
