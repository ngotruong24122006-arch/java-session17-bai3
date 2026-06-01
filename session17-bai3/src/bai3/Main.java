package bai3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookManager manager =
                new BookManager();

        int choice;

        do {

            System.out.println("\n===== LIBRARY =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Cập nhật sách");
            System.out.println("3. Xóa sách");
            System.out.println("4. Tìm theo tác giả");
            System.out.println("5. Hiển thị tất cả");
            System.out.println("0. Thoát");

            try {

                System.out.print("Chọn: ");
                choice =
                        Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Tên sách: ");
                        String title =
                                sc.nextLine();

                        System.out.print("Tác giả: ");
                        String author =
                                sc.nextLine();

                        System.out.print("Năm XB: ");
                        int year =
                                Integer.parseInt(
                                        sc.nextLine());

                        System.out.print("Giá: ");
                        double price =
                                Double.parseDouble(
                                        sc.nextLine());

                        manager.addBook(
                                new Book(
                                        title,
                                        author,
                                        year,
                                        price));

                        break;

                    case 2:

                        System.out.print("ID: ");
                        int id =
                                Integer.parseInt(
                                        sc.nextLine());

                        System.out.print("Tên mới: ");
                        String t =
                                sc.nextLine();

                        System.out.print("Tác giả mới: ");
                        String a =
                                sc.nextLine();

                        System.out.print("Năm mới: ");
                        int y =
                                Integer.parseInt(
                                        sc.nextLine());

                        System.out.print("Giá mới: ");
                        double p =
                                Double.parseDouble(
                                        sc.nextLine());

                        manager.updateBook(
                                id,
                                new Book(t, a, y, p));

                        break;

                    case 3:

                        System.out.print("ID cần xóa: ");
                        int deleteId =
                                Integer.parseInt(
                                        sc.nextLine());

                        manager.deleteBook(deleteId);
                        break;

                    case 4:

                        System.out.print("Tác giả: ");
                        String search =
                                sc.nextLine();

                        manager.findBooksByAuthor(search);
                        break;

                    case 5:

                        manager.listAllBooks();
                        break;

                    case 0:

                        System.out.println("Thoát!");
                        break;

                    default:

                        System.out.println(
                                "Lựa chọn không hợp lệ!");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Sai kiểu dữ liệu!");

                choice = -1;
            }

        } while (choice != 0);

        sc.close();
    }
}
