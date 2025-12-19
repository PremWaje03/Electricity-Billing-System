package electricity.billing.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class database {

    public Connection connection;
    public Statement statement;

    private static final String URL = "jdbc:mysql://localhost:3306/Bill_system?useSSL=false";
    private static final String USER = "root";         // ← your MySQL username
    private static final String PASS = "Prem7276";     // ← your MySQL password

    public database() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(URL, USER, PASS);

            statement = connection.createStatement();

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("DATABASE CONNECTION FAILED");
            e.printStackTrace();
        }
    }

    // Utility method to clean resources safely
    public static void closeQuietly(AutoCloseable c) {
        try {
            if (c != null) c.close();
        } catch (Exception ignored) {}
    }
}
