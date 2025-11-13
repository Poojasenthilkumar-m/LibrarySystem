package com.library;

public class Book {
    private int id;
    private String title;
    private String author;
    private int year;
    private int copies;

    public Book(int id, String title, String author, int year, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.copies = copies;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public int getCopies() { return copies; }

    public void setCopies(int copies) { this.copies = copies; }

    @Override
    public String toString() {
        return String.format("[%d] %s — %s (%d) copies: %d",
                id, title, author, year, copies);
    }
}
