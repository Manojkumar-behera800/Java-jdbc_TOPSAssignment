package GymJdbc;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StatementVsPrepared {

    public static int deactivateUnsafe(String name) throws SQLException {

        Connection con = null;
        Statement st = null;

        try {
            con = GymDb.getConnection();
            st = con.createStatement();

            String sql = "UPDATE members SET status = 'INACTIVE' "
                    + "WHERE full_name = '" + name + "'";

            return st.executeUpdate(sql);

        } finally {
            if (st != null) {
                st.close();
            }

            if (con != null) {
                con.close();
            }
        }
    }

    public static int deactivateSafe(String name) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = GymDb.getConnection();

            String sql = "UPDATE members SET status = 'INACTIVE' "
                    + "WHERE full_name = ?";

            ps = con.prepareStatement(sql);

            ps.setString(1, name);

            return ps.executeUpdate();

        } finally {
            if (ps != null) {
                ps.close();
            }

            if (con != null) {
                con.close();
            }
        }
    }

    public static void main(String[] args) throws SQLException {

        String name = "Asha Patel";

        System.out.println("Normal Name Test:");

        int a = deactivateUnsafe(name);
        System.out.println("Unsafe rows affected: " + a);

        int b = deactivateSafe(name);
        System.out.println("Safe rows affected: " + b);

        String input = "x' OR '1'='1";

        System.out.println("\nSQL Injection Test:");

        int c = deactivateUnsafe(input);
        System.out.println("Unsafe rows affected: " + c);

        int d = deactivateSafe(input);
        System.out.println("Safe rows affected: " + d);

        
    }
}

