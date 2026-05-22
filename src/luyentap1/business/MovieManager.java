package luyentap1.business;

import luyentap1.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {
    private List<T> list;

    public MovieManager() {
        this.list = new ArrayList<>();
    }

    // 1. Thêm phim
    public void addMovie(T movie) {
        list.add(movie);
        System.out.println(" Thêm phim thành công!");
    }

    // Hỗ trợ tìm kiếm phim theo ID trong danh sách nội bộ
    public T findById(String id) {
        for (T m : list) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    // 2. Sửa phim
    public boolean updateMovie(String id, String newTitle, String newDirector, java.time.LocalDate newDate, double newRating) {
        T movie = findById(id);
        if (movie != null) {
            movie.setTitle(newTitle);
            movie.setDirector(newDirector);
            movie.setReleaseDate(newDate);
            movie.setRating(newRating);
            return true;
        }
        return false;
    }

    // 3. Xóa phim
    public boolean deleteMovie(String id) {
        T movie = findById(id);
        if (movie != null) {
            list.remove(movie);
            return true;
        }
        return false;
    }

    // 4. Hiển thị danh sách
    public void displayAll() {
        if (list.isEmpty()) {
            System.out.println("Danh sách phim trống.");
            return;
        }
        for (T movie : list) {
            System.out.println(movie);
        }
    }

    // 5. Tìm kiếm theo tên
    public void searchByTitle(String title) {
        boolean found = false;
        for (T movie : list) {
            if (movie.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim");
        }
    }

    // 6. Lọc phim theo rating > 8.0
    public void filterByHighRating() {
        boolean found = false;
        for (T movie : list) {
            if (movie.getRating() > 8.0) {
                System.out.println(movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có phim nào có rating > 8.0");
        }
    }
}
