#include <iostream>
#include <vector>
#include <string>

using namespace std;

class Book {
public:
    int id;
    string title;
    string author;
    bool isIssued;

    Book(int i, string t, string a) : id(i), title(t), author(a), isIssued(false) {}
};

class Library {
private:
    vector<Book> books;

public:
    void addBook(int id, string title, string author) {
        books.emplace_back(id, title, author);
        cout << "Book Added!\n";
    }

    void issueBook(int id) {
        for (auto &b : books) {
            if (b.id == id && !b.isIssued) {
                b.isIssued = true;
                cout << "Book Issued!\n";
                return;
            }
        }
        cout << "Book not available or wrong ID.\n";
    }

    void returnBook(int id) {
        for (auto &b : books) {
            if (b.id == id && b.isIssued) {
                b.isIssued = false;
                cout << "Book Returned!\n";
                return;
            }
        }
        cout << "Invalid return.\n";
    }

    void showBooks() {
        cout << "\n--- Library Books ---\n";
        for (const auto &b : books) {
            cout << "ID: " << b.id << " | " << b.title << " by " << b.author 
                 << " | " << (b.isIssued ? "Issued" : "Available") << endl;
        }
    }
};

int main() {
    Library lib;
    lib.addBook(101, "C++ Primer", "Stanley");
    lib.addBook(102, "Effective C++", "Scott");
    
    lib.showBooks();
    lib.issueBook(101);
    lib.showBooks();
    lib.returnBook(101);
    lib.showBooks();

    return 0;
}