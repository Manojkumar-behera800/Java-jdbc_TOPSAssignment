package LibraryJdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookTemplate {

    public static void main(String[] args) {

        String sql = "SELECT title FROM books";

        try (
            Connection con = DbConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();
        ) {

            System.out.println("===== ALL BOOK TITLES =====");

            while (rs.next()) {

                System.out.println(rs.getString("title"));
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}

