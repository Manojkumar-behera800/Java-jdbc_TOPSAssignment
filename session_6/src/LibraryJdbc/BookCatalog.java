package LibraryJdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookCatalog {

    public static void listByCategory(String category) {

        String sql = "SELECT * FROM books WHERE category = ?";

        try (
            Connection con = DbConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== " + category + " BOOKS =====");

                while (rs.next()) {

                    found = true;

                    System.out.println(
                            rs.getInt("book_id") + " | " +
                            rs.getString("title") + " | " +
                            rs.getString("author") + " | " +
                            rs.getString("category") + " | " +
                            rs.getInt("copies_available"));
                }

                if (!found) {
                    System.out.println("No books found in " + category);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Could not read books: " + e.getMessage());
        }
    }


    public static void main(String[] args) {

        listByCategory("Science");

        listByCategory("Poetry");

    }
}

