package PgAllotment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BulkAllotment {

    // Count residents

    public static int getCount(Connection con) throws SQLException {

        String sql = "SELECT COUNT(*) FROM residents";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        int count = 0;

        if (rs.next()) {
            count = rs.getInt(1);
        }

        rs.close();
        ps.close();

        return count;
    }


    // Bulk insert

    public static void insertResidents(boolean addInvalid) {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = PgDb.getConnection();

            int before = getCount(con);

            System.out.println("\nBefore Insert: " + before);

            con.setAutoCommit(false);

            String sql = "INSERT INTO residents "
                    + "(full_name, home_city, room_no) "
                    + "VALUES (?, ?, ?)";

            ps = con.prepareStatement(sql);

            String names[] = {
                "Suresh Kumar",
                "Ramesh Patel",
                "Amit Sharma",
                "Priya Singh",
                "Neha Verma",
                "Karan Mehta"
            };

            String cities[] = {
                "Surat",
                "Mumbai",
                "Delhi",
                "Ahmedabad",
                "Rajkot",
                "Pune"
            };

            String rooms[] = {
                "R102",
                "R103",
                "R104",
                "R201",
                "R202",
                "R203"
            };

            // Add 6 valid residents

            for (int i = 0; i < names.length; i++) {

                ps.setString(1, names[i]);
                ps.setString(2, cities[i]);
                ps.setString(3, rooms[i]);

                ps.addBatch();
            }

            // Add invalid seventh resident

            if (addInvalid) {

                String longName =
                        "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                        + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                        + "ABCDEFGHIJKLMNOPQR";

                ps.setString(1, longName);
                ps.setString(2, "Surat");
                ps.setString(3, "R204");

                ps.addBatch();
            }

            // Execute batch

            int result[] = ps.executeBatch();

            con.commit();

            System.out.println("Batch inserted successfully");

            System.out.println(
                    "Batch results: " + result.length);

        } catch (SQLException e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println("Batch failed: " + e.getMessage());

            System.out.println("Transaction rollback successful");

        } finally {

            try {
                if (ps != null) ps.close();

                if (con != null) {

                    int after = getCount(con);

                    System.out.println("After Insert: " + after);

                    con.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    public static void main(String[] args) {

        System.out.println("===== FIRST RUN: 6 VALID RESIDENTS =====");

        insertResidents(false);


        System.out.println("\n===== SECOND RUN: 7 RESIDENTS =====");

        insertResidents(true);
    }
}

