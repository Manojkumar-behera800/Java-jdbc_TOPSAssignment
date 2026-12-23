package GymJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymDb {

    public static Connection getConnection() throws SQLException {

        String url = GymConnectionInfo.buildUrl(
                "localhost", 3306, "gym_db");

        return DriverManager.getConnection(
                url,
                GymConnectionInfo.USER,
                GymConnectionInfo.PASSWORD
        );
    }
}

