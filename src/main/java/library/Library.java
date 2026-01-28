package main.java.library;

import java.util.*;

public class Library {

    private ArrayList<Book> books = FileHandler.loadBooks();
    private ArrayList<Member> members = FileHandler.loadMembers();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered!");
    }

    public void displayBooks() {
        System.out.println("\nBooks List:");
        for (Book b : books) {
            System.out.println(b.getIsbn() + " | " + b.getTitle() + " | " + b.getAuthor() +
                    " | Available: " + b.isAvailable());
        }
    }

    public void borrowBook(String memberId, String isbn) {
        Book book = books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
        Member member = members.stream().filter(m -> m.getId().equals(memberId)).findFirst().orElse(null);

        if (book == null || member == null) {
            System.out.println("Invalid member or book.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book already borrowed.");
            return;
        }

        book.setAvailable(false);
        member.borrowBook(isbn);
        System.out.println("Book borrowed successfully!");
    }

    public void returnBook(String memberId, String isbn) {
        Member member = members.stream().filter(m -> m.getId().equals(memberId)).findFirst().orElse(null);
        Book book = books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);

        if (member == null || book == null) {
            System.out.println("Invalid return request.");
            return;
        }

        member.returnBook(isbn);
        book.setAvailable(true);
        System.out.println("Book returned successfully!");
    }

    public void searchBook(String keyword) {
        System.out.println("Search Results:");
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b.getTitle() + " by " + b.getAuthor());
            }
        }
    }

    public void showStatistics() {
        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());
    }

    public void saveAll() {
        FileHandler.saveBooks(books);
        FileHandler.saveMembers(members);
    }
}