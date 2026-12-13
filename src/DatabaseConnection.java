
package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/emergency_sos";

    private static final String USER = "root";

    private static final String PASSWORD = "@Kaushki09";

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Database connected successfully!");

            return con;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");

            e.printStackTrace();

            return null;
        }
    }

    public static void main(String[] args) {

        Connection con = getConnection();

        if (con != null) {

            try {
                con.close();
                System.out.println("Connection closed.");

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
