package model;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    // Getter এবং Setter মেথড
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public void setIssued(boolean issued) { isIssued = issued; }

    // JTable-এ দেখানোর জন্য একটি টো-স্ট্রিং ওভাররাইড (ঐচ্ছিক)
    @Override
    public String toString() {
        return bookId + " - " + title + " by " + author;
    }
}