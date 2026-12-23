package PgAllotment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RoomLoader {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement ps = null;

        String roomNo[] = {
            "R101", "R102", "R103", "R104",
            "R201", "R202", "R203", "R204"
        };

        int capacity[] = {
            2, 3, 2, 3, 2, 3, 2, 3
        };

        double rent[] = {
            4000, 4500, 5000, 5500,
            6000, 6500, 7000, 7500
        };

        try {

            con = PgDb.getConnection();

            String sql = "INSERT INTO rooms "
                       + "(room_no, capacity, monthly_rent) "
                       + "VALUES (?, ?, ?)";

            ps = con.prepareStatement(sql);

            for (int i = 0; i < roomNo.length; i++) {

                ps.setString(1, roomNo[i]);
                ps.setInt(2, capacity[i]);
                ps.setDouble(3, rent[i]);

                ps.addBatch();
            }

            int result[] = ps.executeBatch();

            System.out.println("Rooms inserted successfully");

            System.out.println(
                    "Total batch results: " + result.length);

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            try {
                if (ps != null) ps.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

