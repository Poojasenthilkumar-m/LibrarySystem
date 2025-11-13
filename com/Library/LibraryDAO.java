package com.library;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class LibraryDAO {

    public void addBook(String title, String author, int year, int copies) {
        Book b = new Book(Database.nextBookId(), title, author, year, copies);
        Database.books.add(b);
        System.out.println("✅ Book added.");
    }

    public List<Book> listBooks() {
        return Database.books;
    }

    public List<Book> searchBooks(String keyword) {
        return Database.books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase())
                        || b.getAuthor().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void addMember(String name, String email) {
        Member m = new Member(Database.nextMemberId(), name, email);
        Database.members.add(m);
        System.out.println("✅ Member added.");
    }

    public List<Member> listMembers() {
        return Database.members;
    }

    public boolean borrowBook(int memberId, int bookId) {
        Optional<Member> mOpt = Database.members.stream()
                .filter(m -> m.getId() == memberId).findFirst();
        Optional<Book> bOpt = Database.books.stream()
                .filter(b -> b.getId() == bookId).findFirst();

        if (mOpt.isEmpty() || bOpt.isEmpty()) {
            System.out.println("⚠️ Invalid IDs.");
            return false;
        }

        Book b = bOpt.get();
        if (b.getCopies() <= 0) {
            System.out.println("⚠️ No copies available.");
            return false;
        }

        b.setCopies(b.getCopies() - 1);
        Database.Borrow borrow = new Database.Borrow(
                Database.nextBorrowId(), mOpt.get(), b, LocalDate.now().toString());
        Database.borrows.add(borrow);
        System.out.println("✅ Book borrowed.");
        return true;
    }

    public boolean returnBook(int borrowId) {
        Optional<Database.Borrow> brOpt = Database.borrows.stream()
                .filter(br -> br.id == borrowId && br.returnDate == null)
                .findFirst();
        if (brOpt.isEmpty()) {
            System.out.println("⚠️ Borrow ID not found or already returned.");
            return false;
        }

        Database.Borrow br = brOpt.get();
        br.returnDate = LocalDate.now().toString();
        br.book.setCopies(br.book.getCopies() + 1);
        System.out.println("✅ Book returned.");
        return true;
    }

    public List<String> listCurrentBorrows() {
        return Database.borrows.stream()
                .filter(br -> br.returnDate == null)
                .map(br -> String.format("[%d] %s borrowed \"%s\" on %s",
                        br.id, br.member.getName(), br.book.getTitle(), br.borrowDate))
                .collect(Collectors.toList());
    }
}
