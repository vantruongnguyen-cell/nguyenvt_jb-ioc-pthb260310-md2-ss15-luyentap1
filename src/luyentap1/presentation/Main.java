package luyentap1.presentation;

import luyentap1.business.MovieManager;
import luyentap1.model.Movie;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MovieManager<Movie> manager = new MovieManager<>();
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Thêm sẵn vài bộ phim demo cho đỡ trống danh sách
        manager.addMovie(new Movie("M01", "Inception", "Christopher Nolan", LocalDate.parse("2010-07-16"), 8.8));
        manager.addMovie(new Movie("M02", "Interstellar", "Christopher Nolan", LocalDate.parse("2014-11-07"), 8.7));
        manager.addMovie(new Movie("M03", "Fast & Furious 9", "Justin Lin", LocalDate.parse("2021-06-25"), 5.2));

        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ PHIM =====");
            System.out.println("1. Thêm phim mới");
            System.out.println("2. Sửa thông tin phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị danh sách phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim có rating > 8.0");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng (0-6): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Lỗi: Vui lòng nhập vào một số nguyên từ 0 đến 6!");
                continue;
            }

            switch (choice) {
                case 1: // THÊM PHIM
                    System.out.println("\n--- Thêm phim mới ---");
                    System.out.print("Nhập ID phim: ");
                    String id = scanner.nextLine();
                    if (manager.findById(id) != null) {
                        System.out.println(" Lỗi: ID này đã tồn tại!");
                        break;
                    }
                    System.out.print("Nhập tên phim: ");
                    String title = scanner.nextLine();
                    System.out.print("Nhập đạo diễn: ");
                    String director = scanner.nextLine();

                    // Bắt lỗi định dạng ngày
                    LocalDate releaseDate = null;
                    while (releaseDate == null) {
                        System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
                        try {
                            releaseDate = LocalDate.parse(scanner.nextLine(), formatter);
                        } catch (DateTimeParseException e) {
                            System.out.println(" Lỗi định dạng! Vui lòng nhập đúng kiểu yyyy-MM-dd (Ví dụ: 2023-10-25).");
                        }
                    }

                    // Bắt lỗi định dạng số rating
                    double rating = -1;
                    while (rating < 0 || rating > 10) {
                        System.out.print("Nhập rating (0.0 - 10.0): ");
                        try {
                            rating = Double.parseDouble(scanner.nextLine());
                            if (rating < 0 || rating > 10) {
                                System.out.println("Rating phải nằm trong khoảng từ 0 đến 10!");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println(" Lỗi: Rating phải là một số thực!");
                        }
                    }

                    Movie newMovie = new Movie(id, title, director, releaseDate, rating);
                    manager.addMovie(newMovie);
                    break;

                case 2: // SỬA PHIM
                    System.out.println("\n--- Sửa thông tin phim ---");
                    System.out.print("Nhập ID phim cần sửa: ");
                    String updateId = scanner.nextLine();
                    if (manager.findById(updateId) == null) {
                        System.out.println("Không tìm thấy phim có ID: " + updateId);
                        break;
                    }

                    System.out.print("Nhập tên mới: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Nhập đạo diễn mới: ");
                    String newDirector = scanner.nextLine();

                    LocalDate newDate = null;
                    while (newDate == null) {
                        System.out.print("Nhập ngày phát hành mới (yyyy-MM-dd): ");
                        try {
                            newDate = LocalDate.parse(scanner.nextLine(), formatter);
                        } catch (DateTimeParseException e) {
                            System.out.println(" Lỗi định dạng yyyy-MM-dd! Thử lại.");
                        }
                    }

                    double newRating = -1;
                    while (newRating < 0 || newRating > 10) {
                        System.out.print("Nhập rating mới (0.0 - 10.0): ");
                        try {
                            newRating = Double.parseDouble(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println(" Lỗi: Rating phải là một số!");
                        }
                    }

                    manager.updateMovie(updateId, newTitle, newDirector, newDate, newRating);
                    System.out.println(" Cập nhật thành công!");
                    break;

                case 3: // XÓA PHIM
                    System.out.println("\n--- Xóa phim ---");
                    System.out.print("Nhập ID phim cần xóa: ");
                    String deleteId = scanner.nextLine();
                    if (manager.deleteMovie(deleteId)) {
                        System.out.println(" Xóa phim thành công!");
                    } else {
                        System.out.println(" Không tìm thấy phim có ID này để xóa.");
                    }
                    break;

                case 4: // HIỂN THỊ
                    System.out.println("\n--- Danh sách phim hiện có ---");
                    manager.displayAll();
                    break;

                case 5: // TÌM KIẾM
                    System.out.print("\nNhập tên phim muốn tìm: ");
                    String searchTitle = scanner.nextLine();
                    manager.searchByTitle(searchTitle);
                    break;

                case 6: // LỌC RATING > 8.0
                    System.out.println("\n--- Phim có rating > 8.0) ---");
                    manager.filterByHighRating();
                    break;

                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình! Tạm biệt.");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Chức năng không hợp lệ, vui lòng chọn từ 0 đến 6.");
            }
        }
    }
}
