package com.library;

import java.util.*;

public class Database {
    public static final List<Book> books = new ArrayList<>();
    public static final List<Member> members = new ArrayList<>();
    public static final List<Borrow> borrows = new ArrayList<>();

    private static int bookId = 1;
    private static int memberId = 1;
    private static int borrowId = 1;

    public static int nextBookId() { return bookId++; }
    public static int nextMemberId() { return memberId++; }
    public static int nextBorrowId() { return borrowId++; }

    // Inner class for borrow record
    public static class Borrow {
        public int id;
        public Member member;
        public Book book;
        public String borrowDate;
        public String returnDate;

        public Borrow(int id, Member m, Book b, String date) {
            this.id = id;
            this.member = m;
            this.book = b;
            this.borrowDate = date;
        }
    }
}
