package loginform;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/smiu";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection DbConnection() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected!");
            return con;
        } catch (SQLException e) {
            System.out.println("Database error" + e.getMessage());
            return null;
        }
    }
}
