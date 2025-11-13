package com.library;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final LibraryDAO dao = new LibraryDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("📚 Library Management System (In-Memory)");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addBook(); break;
                case "2": listBooks(); break;
                case "3": searchBooks(); break;
                case "4": addMember(); break;
                case "5": listMembers(); break;
                case "6": borrowBook(); break;
                case "7": returnBook(); break;
                case "8": listBorrows(); break;
                case "0": running = false; break;
                default: System.out.println("❌ Invalid option."); 
            }
        }
        System.out.println("👋 Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1) Add Book");
        System.out.println("2) List Books");
        System.out.println("3) Search Books");
        System.out.println("4) Add Member");
        System.out.println("5) List Members");
        System.out.println("6) Borrow Book");
        System.out.println("7) Return Book");
        System.out.println("8) List Current Borrows");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void addBook() {
        System.out.print("Title: "); String t = scanner.nextLine();
        System.out.print("Author: "); String a = scanner.nextLine();
        System.out.print("Year: "); int y = readInt();
        System.out.print("Copies: "); int c = readInt();
        dao.addBook(t, a, y, c);
    }

    private static void listBooks() {
        List<Book> books = dao.listBooks();
        if (books.isEmpty()) System.out.println("No books found.");
        else books.forEach(System.out::println);
    }

    private static void searchBooks() {
        System.out.print("Keyword: ");
        String k = scanner.nextLine();
        List<Book> books = dao.searchBooks(k);
        if (books.isEmpty()) System.out.println("No matches found.");
        else books.forEach(System.out::println);
    }

    private static void addMember() {
        System.out.print("Name: "); String n = scanner.nextLine();
        System.out.print("Email: "); String e = scanner.nextLine();
        dao.addMember(n, e);
    }

    private static void listMembers() {
        List<Member> m = dao.listMembers();
        if (m.isEmpty()) System.out.println("No members found.");
        else m.forEach(System.out::println);
    }

    private static void borrowBook() {
        System.out.print("Member ID: "); int mid = readInt();
        System.out.print("Book ID: "); int bid = readInt();
        dao.borrowBook(mid, bid);
    }

    private static void returnBook() {
        System.out.print("Borrow ID: "); int bid = readInt();
        dao.returnBook(bid);
    }

    private static void listBorrows() {
        List<String> list = dao.listCurrentBorrows();
        if (list.isEmpty()) System.out.println("No current borrows.");
        else list.forEach(System.out::println);
    }

    private static int readInt() {
        try { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (Exception e) { return 0; }
    }
}
