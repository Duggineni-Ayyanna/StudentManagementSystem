package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // change these to match your MySQL setup
    static String url = "jdbc:mysql://localhost:3306/student_management_system";
    static String username = "root";
    static String password = "1234A";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Add mysql-connector jar to lib/.");
        }
        Connection con = DriverManager.getConnection(url, username, password);
        return con;
    }
}
