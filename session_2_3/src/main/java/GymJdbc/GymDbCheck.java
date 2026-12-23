package GymJdbc;

import java.sql.Connection;
import java.sql.SQLException;

public class GymDbCheck {

    public static void main(String[] args) throws SQLException {

        Connection con = GymDb.getConnection();

        try {
            // Database name
            System.out.println(con.getCatalog());

            // Check connection validity
            System.out.println(con.isValid(2));

        } finally {
            con.close();
        }

        // Check connection closed or not
        System.out.println(con.isClosed());
    }
}

