#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Book {
    int id;
    string title;
    bool available;
};

vector<Book> books;

void addBook() {
    Book b;
    cout << "ID: "; cin >> b.id;
    cout << "Title: "; cin >> b.title;
    b.available = true;
    books.push_back(b);
    cout << "Book added!\n";
}

void showBooks() {
    for (auto &b : books)
        cout << b.id << ". " << b.title << " [" << (b.available ? "Available" : "Borrowed") << "]\n";
}

void borrowBook() {
    int id;
    cout << "Book ID: "; cin >> id;
    for (auto &b : books)
        if (b.id == id) {
            if (b.available) { b.available = false; cout << "Borrowed!\n"; }
            else cout << "Already borrowed!\n";
            return;
        }
    cout << "Book not found!\n";
}

void returnBook() {
    int id;
    cout << "Book ID: "; cin >> id;
    for (auto &b : books)
        if (b.id == id) { b.available = true; cout << "Returned!\n"; return; }
    cout << "Not found!\n";
}

int main() {
    int choice;
    while (true) {
        cout << "\n1. Add Book\n2. Show Books\n3. Borrow\n4. Return\n5. Exit\nChoice: ";
        cin >> choice;
        switch (choice) {
            case 1: addBook(); break;
            case 2: showBooks(); break;
            case 3: borrowBook(); break;
            case 4: returnBook(); break;
            case 5: return 0;
            default: cout << "Invalid!\n";
        }
    }
}