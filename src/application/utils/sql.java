package application.utils;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class sql {

    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/student_performance"; // Update with your DB name
    private static final String DATABASE_USER = "root";  // Update with your MySQL username
    private static final String DATABASE_PASSWORD = "root";  // Update with your MySQL password

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver loaded");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASSWORD);
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

