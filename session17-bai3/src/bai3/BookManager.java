package bai3;

import java.sql.*;

public class BookManager {

    private final String URL =
            "jdbc:postgresql://localhost:5432/library_db";
    private final String USER = "postgres";
    private final String PASSWORD = "123456";

    public void addBook(Book book) {

        String check =
                "SELECT * FROM books WHERE title=? AND author=?";

        String insert =
                "INSERT INTO books(title,author,published_year,price) VALUES(?,?,?,?)";

        try (Connection conn =
                     DriverManager.getConnection(URL, USER, PASSWORD)) {

            PreparedStatement psCheck =
                    conn.prepareStatement(check);

            psCheck.setString(1, book.getTitle());
            psCheck.setString(2, book.getAuthor());

            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                System.out.println("Sách đã tồn tại!");
                return;
            }

            PreparedStatement ps =
                    conn.prepareStatement(insert);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());

            ps.executeUpdate();

            System.out.println("Thêm sách thành công!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateBook(int id, Book book) {

        String check =
                "SELECT * FROM books WHERE id=?";

        String update =
                "UPDATE books SET title=?, author=?, published_year=?, price=? WHERE id=?";

        try (Connection conn =
                     DriverManager.getConnection(URL, USER, PASSWORD)) {

            PreparedStatement psCheck =
                    conn.prepareStatement(check);

            psCheck.setInt(1, id);

            ResultSet rs =
                    psCheck.executeQuery();

            if (!rs.next()) {
                System.out.println("Không tìm thấy sách!");
                return;
            }

            PreparedStatement ps =
                    conn.prepareStatement(update);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, id);

            ps.executeUpdate();

            System.out.println("Cập nhật thành công!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteBook(int id) {

        String sql =
                "DELETE FROM books WHERE id=?";

        try (Connection conn =
                     DriverManager.getConnection(URL, USER, PASSWORD);

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0)
                System.out.println("Xóa thành công!");
            else
                System.out.println("Không tìm thấy sách!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void findBooksByAuthor(String author) {

        String sql =
                "SELECT * FROM books WHERE author ILIKE ?";

        try (Connection conn =
                     DriverManager.getConnection(URL, USER, PASSWORD);

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, "%" + author + "%");

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("published_year") + " | " +
                                rs.getDouble("price"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void listAllBooks() {

        String sql =
                "SELECT * FROM books";

        try (Connection conn =
                     DriverManager.getConnection(URL, USER, PASSWORD);

             Statement st =
                     conn.createStatement()) {

            ResultSet rs =
                    st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("published_year") + " | " +
                                rs.getDouble("price"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
