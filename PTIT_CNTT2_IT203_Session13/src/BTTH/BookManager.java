package BTTH;

import java.util.ArrayList;

public class BookManager implements IManager<Book> {
    public ArrayList<Book> listBook = new ArrayList<>();

    @Override
    public void add(Book newBook) {
        listBook.add(newBook);
        System.out.println("Thêm sách mới thành công.");
    }

    @Override
    public void update(Book newBook) {
        for (int i = 0; i < listBook.size(); i++) {
            if (listBook.get(i).getId() == newBook.getId()) {
                listBook.set(i, newBook);
                System.out.println("Cập nhật thông tin sách thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sách có ID: " + newBook.getId());
    }

    @Override
    public void delete(int id) {
        for (Book element : listBook) {
            if (element.getId() == id) {
                listBook.remove(element);
                System.out.println("Xoá sách thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy sách có ID: " + id);
    }

    @Override
    public void displayAll() {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống.");
        } else {
            System.out.println("--- DANH SÁCH SÁCH TRONG THƯ VIỆN ---");
            for (Book element : listBook) {
                System.out.printf("ID: %d - Title: %-20s - Author: %-15s - CategoryID: %d\n", element.getId(), element.getTitle(), element.getAuthor(), element.getCategoryId());
            }
        }
    }
}