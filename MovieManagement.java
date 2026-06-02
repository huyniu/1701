package bai1701;
import java.sql.*;
public class MovieManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/movie_management";
    private static final String USER = "postgres";
    private static final String PASSWORD = "mat_khau_cua_ban";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addMovie(String title, String director, int year) {
        String sql = "{CALL add_movie(?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, director);
            stmt.setInt(3, year);
            stmt.execute();
            System.out.println("-> Thêm phim thành công vào PostgreSQL!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm phim: " + e.getMessage());
        }
    }

    public void listMovies() {
        String sql = "SELECT * FROM list_movies()";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n--- DANH SÁCH PHIM (POSTGRESQL) ---");
            System.out.printf("%-5s | %-25s | %-20s | %-10s\n", "ID", "Tiêu đề", "Đạo diễn", "Năm PH");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d | %-25s | %-20s | %-10d\n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("year"));
            }
            if (!hasData) {
                System.out.println("Chưa có bộ phim nào trong cơ sở dữ liệu.");
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phim: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        String sql = "{CALL update_movie(?, ?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, title);
            stmt.setString(3, director);
            stmt.setInt(4, year);
            stmt.execute();
            System.out.println("-> Đã thực thi lệnh cập nhật thông tin phim!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật phim: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {
        String sql = "{CALL delete_movie(?)}";
        try (Connection conn = getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setInt(1, id);
            stmt.execute();
            System.out.println("-> Đã thực thi lệnh xóa phim!");

        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa phim: " + e.getMessage());
        }
    }
}
