package GymJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymConnectionTest {

    public static boolean tryConnect(String url, String user, String password) {

        Connection con = null;

        try {
            con = DriverManager.getConnection(url, user, password);

            System.out.println("Connection successful.");
            return true;

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage()
                    + " | SQLState: " + e.getSQLState()
                    + " | ErrorCode: " + e.getErrorCode());

            return false;

        } finally {

            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println("Close Error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws SQLException {

        String url = GymConnectionInfo.buildUrl("localhost", 3306, "gym_db");

        String user = GymConnectionInfo.USER;
        String password = GymConnectionInfo.PASSWORD;

        Connection con = null;

        try {
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to gym_db");

        } finally {
            if (con != null) {
                con.close();
            }
        }
        System.out.println("\nCorrect Details:");
        boolean result1 = tryConnect(url, user, password);
        System.out.println("Result: " + result1);

        System.out.println("\nWrong Password:");
        boolean result2 = tryConnect(url, user, "wrong123");
        System.out.println("Result: " + result2);

        System.out.println("\nWrong Database:");

        String wrongUrl = GymConnectionInfo.buildUrl(
                "localhost", 3306, "gym_dbx");

        boolean result3 = tryConnect(wrongUrl, user, password);
        System.out.println("Result: " + result3);
    }
}

