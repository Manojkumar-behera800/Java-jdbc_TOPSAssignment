package Gymjdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberOps {

    public static void showMembersByCity(String city) {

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

            String sql = "SELECT member_id, full_name, plan, monthly_fee "
                       + "FROM members WHERE city = ?";

            ps = con.prepareStatement(sql);
            ps.setString(1, city);

            rs = ps.executeQuery();

            boolean found = false;

            System.out.printf("%-10s %-22s %-12s %-12s%n",
                    "ID", "Name", "Plan", "Monthly Fee");

            while (rs.next()) {

                found = true;

                System.out.printf("%-10d %-22s %-12s ₹%-10.2f%n",
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee"));
            }

            if (!found) {
                System.out.println("No members found in " + city);
            }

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


    public static ArrayList<Member> getAllMembers() {

        ArrayList<Member> list = new ArrayList<>();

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

            String sql = "SELECT * FROM members ORDER BY full_name";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("city"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee")
                );

                list.add(m);
            }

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

        return list;
    }


    public static ArrayList<Member> getMembersPage(
            int pageNumber, int pageSize, String sortColumn) {

        ArrayList<Member> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            if (pageNumber < 1 || pageSize < 1) {
                throw new IllegalArgumentException(
                        "Page number and page size must be positive");
            }

            if ("full_name".equals(sortColumn)) {
                sortColumn = "full_name";

            } else if ("city".equals(sortColumn)) {
                sortColumn = "city";

            } else if ("monthly_fee".equals(sortColumn)) {
                sortColumn = "monthly_fee";

            } else {
                sortColumn = "member_id";
            }

            int offset = (pageNumber - 1) * pageSize;

            String url = GymConnectionInfo.buildUrl(
                    "localhost", 3306, "gym_db");

            con = DriverManager.getConnection(
                    url,
                    GymConnectionInfo.USER,
                    GymConnectionInfo.PASSWORD);

            String sql = "SELECT * FROM members ORDER BY "
                       + sortColumn + " LIMIT ? OFFSET ?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            rs = ps.executeQuery();

            while (rs.next()) {

                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("full_name"),
                        rs.getString("city"),
                        rs.getString("plan"),
                        rs.getDouble("monthly_fee")
                );

                list.add(m);
            }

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

        return list;
    }


    public static void main(String[] args) {

        System.out.println("===== MEMBERS BY CITY =====");

        showMembersByCity("Surat");

        showMembersByCity("Shimla");


        System.out.println("\n===== ALL MEMBERS =====");

        ArrayList<Member> members = getAllMembers();

        System.out.println("Total Members: " + members.size());

        for (Member m : members) {
            System.out.println(m);
        }


        System.out.println("\n===== PAGE 1 =====");

        ArrayList<Member> page1 =
                getMembersPage(1, 4, "monthly_fee");

        for (Member m : page1) {
            System.out.println(m);
        }


        System.out.println("\n===== PAGE 2 =====");

        ArrayList<Member> page2 =
                getMembersPage(2, 4, "monthly_fee");

        for (Member m : page2) {
            System.out.println(m);
        }


        System.out.println("\n===== INVALID SORT COLUMN =====");

        ArrayList<Member> page3 =
                getMembersPage(1, 4, "password");

        for (Member m : page3) {
            System.out.println(m);
        }
    }
}

