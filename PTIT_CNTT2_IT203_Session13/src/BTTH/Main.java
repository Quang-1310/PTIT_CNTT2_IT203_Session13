package BTTH;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static CategoryManager categoryManager = new CategoryManager();
    static BookManager bookManager = new BookManager();
    public static void main(String[] args) {
        int choice;
        int subChoice;
        do {
            System.out.print("""
                    1. Quản lý danh mục
                    2. Quản lý sách
                    3. Thoát
                    """);
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    do {
                        System.out.println("\n---------- QUẢN LÝ DANH MỤC ----------");
                        System.out.print("""
                                1. Thêm danh mục
                                2. Sửa danh mục
                                3. Xoá danh mục
                                4. Hiển thị tất cả danh mục
                                """);
                        System.out.print("Lựa chọn của bạn: ");
                        subChoice = Integer.parseInt(sc.nextLine());
                        switch (subChoice){
                            case 1: {
                                System.out.print("Nhập ID danh mục: ");
                                int id = Integer.parseInt(sc.nextLine());
                                System.out.print("Nhập tên danh mục: ");
                                String name = sc.nextLine();
                                System.out.print("Nhập mô tả: ");
                                String desc = sc.nextLine();
                                categoryManager.add(new Category(id, name, desc));
                                break;
                            }
                            case 2: {
                                System.out.print("Nhập ID danh mục cần sửa: ");
                                int id = Integer.parseInt(sc.nextLine());
                                System.out.print("Nhập tên mới: ");
                                String name = sc.nextLine();
                                System.out.print("Nhập mô tả mới: ");
                                String desc = sc.nextLine();
                                categoryManager.update(new Category(id, name, desc));
                                break;
                            }
                            case 3: {
                                System.out.print("Nhập ID danh mục cần xóa: ");
                                int id = Integer.parseInt(sc.nextLine());
                                categoryManager.delete(id);
                                break;
                            }
                            case 4: {
                                categoryManager.displayAll();
                                break;
                            }
                            case 5:
                                break;
                            default:
                                System.out.println("Lựa chọn không hợp lệ!");
                        }
                    }while(subChoice != 5);
                    break;
                case 2:
                    do {
                        System.out.println("\n---------- QUẢN LÝ SÁCH ----------");
                        System.out.print("""
                                1. Thêm sách
                                2. Sửa sách
                                3. Xoá sách
                                4. Hiển thị tất cả sách
                                """);
                        System.out.print("Lựa chọn của bạn: ");
                        subChoice = Integer.parseInt(sc.nextLine());
                        switch (subChoice){
                            case 1: {
                                System.out.println("Danh sách danh mục hiện có:");
                                categoryManager.displayAll();

                                System.out.print("Nhập ID sách: ");
                                int id = Integer.parseInt(sc.nextLine());
                                System.out.print("Nhập tiêu đề: ");
                                String title = sc.nextLine();
                                System.out.print("Nhập tác giả: ");
                                String author = sc.nextLine();
                                System.out.print("Nhập mã danh mục (CategoryID): ");
                                int catId = Integer.parseInt(sc.nextLine());

                                bookManager.add(new Book(id, title, author, catId));
                                break;
                            }
                            case 2: {
                                System.out.print("Nhập ID sách cần sửa: ");
                                int id = Integer.parseInt(sc.nextLine());
                                System.out.print("Nhập tiêu đề mới: ");
                                String title = sc.nextLine();
                                System.out.print("Nhập tác giả mới: ");
                                String author = sc.nextLine();
                                System.out.print("Nhập mã danh mục mới: ");
                                int catId = Integer.parseInt(sc.nextLine());
                                bookManager.update(new Book(id, title, author, catId));
                                break;
                            }
                            case 3: {
                                System.out.print("Nhập ID sách cần xóa: ");
                                int id = Integer.parseInt(sc.nextLine());
                                bookManager.delete(id);
                                break;
                            }
                            case 4: {
                                bookManager.displayAll();
                                break;
                            }
                            case 5:
                                break;
                            default:
                                System.out.println("Lựa chọn không hợp lệ!");
                        }
                    }while(subChoice != 5);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }while(choice != 3);
    }
}
