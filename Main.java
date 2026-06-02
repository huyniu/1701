package bai1701;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final MovieManagement manager = new MovieManagement();

    public static void main(String[] args) {
        while (true) {
            System.out.println("=== CHƯƠNG TRÌNH QUẢN LÝ PHIM ===");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAddMovie();
                    break;
                case "2":
                    manager.listMovies();
                    break;
                case "3":
                    handleUpdateMovie();
                    break;
                case "4":
                    handleDeleteMovie();
                    break;
                case "5":
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!\n");
            }
        }
    }

    private static void handleAddMovie() {
        try {
            System.out.println("\n--- THÊM PHIM MỚI ---");
            String title = getNonEmptyInput("Nhập tiêu đề: ");
            String director = getNonEmptyInput("Nhập đạo diễn: ");
            int year = getIntInput("Nhập năm phát hành: ");

            manager.addMovie(title, director, year);
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage() + "\n");
        }
    }

    private static void handleUpdateMovie() {
        try {
            System.out.println("\n--- CẬP NHẬT PHIM ---");
            int id = getIntInput("Nhập ID phim cần sửa: ");
            String title = getNonEmptyInput("Nhập tiêu đề mới: ");
            String director = getNonEmptyInput("Nhập đạo diễn mới: ");
            int year = getIntInput("Nhập năm phát hành mới: ");

            manager.updateMovie(id, title, director, year);
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage() + "\n");
        }
    }

    private static void handleDeleteMovie() {
        try {
            System.out.println("\n--- XÓA PHIM ---");
            int id = getIntInput("Nhập ID phim cần xóa: ");

            manager.deleteMovie(id);
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage() + "\n");
        }
    }

    private static String getNonEmptyInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Dữ liệu không được để trống!");
        }
        return input;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Dữ liệu không được để trống!");
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Dữ liệu nhập vào phải là một số nguyên hợp lệ!");
        }
    }
}