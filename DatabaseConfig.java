import java.sql.*;

public class DatabaseConfig {
    public static Connection getConnection() throws SQLException {
        // Port diganti ke 3308 agar sukses tersambung ke XAMPP-mu
        String url = "jdbc:mysql://localhost:3308/db_game";
        String user = "root";
        String pass = "";
        return DriverManager.getConnection(url, user, pass);
    }
}