package GymJdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MemberOps {

    static int addMember(String fullName, String city,
                         String plan, double monthlyFee) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = GymDb.getConnection();

            String sql = "INSERT INTO members "
                    + "(full_name, city, plan, monthly_fee) "
                    + "VALUES (?, ?, ?, ?)";

            ps = con.prepareStatement(sql);

            ps.setString(1, fullName);
            ps.setString(2, city);
            ps.setString(3, plan);
            ps.setDouble(4, monthlyFee);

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

    static int renewPlan(int memberId, String newPlan,
                         double newFee) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = GymDb.getConnection();

            String sql = "UPDATE members SET plan = ?, monthly_fee = ? "
                    + "WHERE member_id = ?";

            ps = con.prepareStatement(sql);

            ps.setString(1, newPlan);
            ps.setDouble(2, newFee);
            ps.setInt(3, memberId);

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

    static int deleteMember(int memberId) throws SQLException {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = GymDb.getConnection();

            String sql = "DELETE FROM members WHERE member_id = ?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, memberId);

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

        System.out.println("Adding Members:");

        int a = addMember("Amit Sharma", "Surat", "MONTHLY", 1200);
        System.out.println("Amit Sharma: " + a + " row affected");

        int b = addMember("Rahul Patel", "Ahmedabad", "QUARTERLY", 3000);
        System.out.println("Rahul Patel: " + b + " row affected");

        int c = addMember("Priya Singh", "Vadodara", "YEARLY", 10000);
        System.out.println("Priya Singh: " + c + " row affected");


        System.out.println("\nRenew Plan:");

        int r1 = renewPlan(2, "YEARLY", 10000);

        if (r1 > 0) {
            System.out.println("Plan renewed");
        } else {
            System.out.println("No member found with id 2");
        }

        int r2 = renewPlan(999, "MONTHLY", 1200);

        if (r2 > 0) {
            System.out.println("Plan renewed");
        } else {
            System.out.println("No member found with id 999");
        }


        // Q4: Delete member id 10
        System.out.println("\nDelete Member:");

        int d1 = deleteMember(10);

        if (d1 > 0) {
            System.out.println("Member id 10 deleted");
        } else {
            System.out.println("No member found with id 10");
        }

        int d2 = deleteMember(999);

        if (d2 > 0) {
            System.out.println("Member id 999 deleted");
        } else {
            System.out.println("No member found with id 999");
        }
    }
}

