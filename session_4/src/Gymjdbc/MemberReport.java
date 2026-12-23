package Gymjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberReport {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("          GYM MEMBERSHIP REPORT");
        System.out.println("==========================================");

        int pageNumber = 1;
        int pageSize = 5;

        System.out.printf("%-8s %-22s %-15s %-12s %-12s%n",
                "ID", "Name", "City", "Plan", "Monthly Fee");


        while (true) {

            ArrayList<Member> list =
                    MemberOps.getMembersPage(
                            pageNumber, pageSize, "monthly_fee");

            if (list.isEmpty()) {
                break;
            }

            for (Member m : list) {

                System.out.printf("%-8d %-22s %-15s %-12s ₹%-10.2f%n",
                        m.getMemberId(),
                        m.getFullName(),
                        m.getCity(),
                        m.getPlan(),
                        m.getMonthlyFee());
            }

            pageNumber++;
        }


//        Total members and monthly fee

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            String url = GymConnectionInfo.buildUrl(
                    "localhost", 3306, "gym_db");

            con = DriverManager.getConnection(
                    url,
                    GymConnectionInfo.USER,
                    GymConnectionInfo.PASSWORD);

            String sql = "SELECT COUNT(*), SUM(monthly_fee) FROM members";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            if (rs.next()) {

                int totalMembers = rs.getInt(1);
                double totalFee = rs.getDouble(2);

                System.out.println("------------------------------------------");

                System.out.printf(
                        "Total members: %d, Monthly fee total: ₹%.2f%n",
                        totalMembers, totalFee);
            }

            System.out.println("==========================================");

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

