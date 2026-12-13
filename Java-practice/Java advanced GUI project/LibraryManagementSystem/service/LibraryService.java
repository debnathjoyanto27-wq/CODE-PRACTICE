package service;

import model.Book;
import model.Member;
import java.util.ArrayList;

public class LibraryService {
    // ডেটা রাখার জন্য ArrayList
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }
    
    public ArrayList<Member> getAllMembers() {
        return members;
    }

    // বই ইস্যু করার লজিক
    public boolean issueBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId && !book.isIssued()) {
                book.setIssued(true);
                return true;
            }
        }
        return false; // বই পাওয়া যায়নি বা অলরেডি ইস্যু করা
    }
}