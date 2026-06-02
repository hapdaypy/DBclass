package porsche.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return getAdminConnection();
    }

    public static Connection getAdminConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/DBTEST";
        String user = "root";
        String password = "1234";

        return DriverManager.getConnection(url, user, password);
    }

    public static Connection getServerConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "1234";

        return DriverManager.getConnection(url, user, password);
    }

    public static Connection getSalesmanConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/DBTEST";
        String user = "user1";
        String password = "1234";

        return DriverManager.getConnection(url, user, password);
    }
}
