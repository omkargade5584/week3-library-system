package main.java.library;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. View Books");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Search Book");
            System.out.println("7. Statistics");
            System.out.println("8. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(isbn, title, author, true));
                }
                case 2 -> {
                    System.out.print("Member ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    library.registerMember(new Member(id, name));
                }
                case 3 -> library.displayBooks();
                case 4 -> {
                    System.out.print("Member ID: ");
                    String id = sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    library.borrowBook(id, isbn);
                }
                case 5 -> {
                    System.out.print("Member ID: ");
                    String id = sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    library.returnBook(id, isbn);
                }
                case 6 -> {
                    System.out.print("Keyword: ");
                    library.searchBook(sc.nextLine());
                }
                case 7 -> library.showStatistics();
                case 8 -> {
                    library.saveAll();
                    System.out.println("Data saved. Goodbye!");
                    return;
                }
            }
        }
    }
}