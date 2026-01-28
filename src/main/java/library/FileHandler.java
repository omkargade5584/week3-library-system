package main.java.library;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("data/books.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                books.add(new Book(data[0], data[1], data[2], Boolean.parseBoolean(data[3])));
            }
        } catch (Exception e) {
            System.out.println("Books file not found, creating new.");
        }
        return books;
    }

    public static ArrayList<Member> loadMembers() {
        ArrayList<Member> members = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("data/members.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Member m = new Member(data[0], data[1]);
                if (data.length > 2 && !data[2].isEmpty()) {
                    for (String isbn : data[2].split(";")) {
                        m.borrowBook(isbn);
                    }
                }
                members.add(m);
            }
        } catch (Exception e) {
            System.out.println("Members file not found, creating new.");
        }
        return members;
    }

    public static void saveBooks(ArrayList<Book> books) {
        try (PrintWriter pw = new PrintWriter("data/books.txt")) {
            for (Book b : books) pw.println(b);
        } catch (Exception e) {
            System.out.println("Error saving books.");
        }
    }

    public static void saveMembers(ArrayList<Member> members) {
        try (PrintWriter pw = new PrintWriter("data/members.txt")) {
            for (Member m : members) pw.println(m);
        } catch (Exception e) {
            System.out.println("Error saving members.");
        }
    }
}