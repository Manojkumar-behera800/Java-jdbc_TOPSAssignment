package PgAllotment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AllotmentService {

    public static boolean allotRoom(
            String fullName, String homeCity, String roomNo) {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = PgDb.getConnection();

            // Transaction start
            con.setAutoCommit(false);

            // Update room occupied

            String update = "UPDATE rooms "
                    + "SET occupied = occupied + 1 "
                    + "WHERE room_no = ? AND occupied < capacity";

            ps = con.prepareStatement(update);

            ps.setString(1, roomNo);

            int rows = ps.executeUpdate();

            ps.close();
            ps = null;

            // Room not available
            if (rows == 0) {

                con.rollback();

                return false;
            }

            // Insert resident

            String insert = "INSERT INTO residents "
                    + "(full_name, home_city, room_no) "
                    + "VALUES (?, ?, ?)";

            ps = con.prepareStatement(insert);

            ps.setString(1, fullName);
            ps.setString(2, homeCity);
            ps.setString(3, roomNo);

            ps.executeUpdate();

            // Transaction successful
            con.commit();

            return true;

        } catch (SQLException e) {

            try {
                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println("Allotment failed: " + e.getMessage());

            return false;

        } finally {

            try {
                if (ps != null) ps.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    // Main method for testing

    public static void main(String[] args) {

        System.out.println("===== ROOM ALLOTMENT TEST =====");

        // Room R101 capacity = 2

        System.out.println(
                "Resident 1: " +
                allotRoom("Rahul Sharma", "Surat", "R101"));

        System.out.println(
                "Resident 2: " +
                allotRoom("Amit Patel", "Ahmedabad", "R101"));

        // Third resident should fail

        System.out.println(
                "Resident 3: " +
                allotRoom("Rohit Kumar", "Mumbai", "R101"));

        // Wrong room number

        System.out.println(
                "Invalid room: " +
                allotRoom("Vikas Singh", "Surat", "R999"));

        // 70-character name should fail and rollback

        String longName =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "ABCDEFGHIJKLMNOPQR";

        System.out.println(
                "Long name: " +
                allotRoom(longName, "Surat", "R102"));
    }
}

