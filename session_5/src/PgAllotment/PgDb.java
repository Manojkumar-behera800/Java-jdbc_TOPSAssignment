package PgAllotment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PgDb {

    public static final String URL =
            "jdbc:mysql://localhost:3306/pg_db";

    public static final String USER = "root";

    public static final String PASSWORD = "your_mysql_password";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

