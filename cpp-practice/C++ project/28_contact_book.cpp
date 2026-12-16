#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Contact {
    string name, phone;
};

int main() {
    vector<Contact> contacts;
    int choice;
    while (true) {
        cout << "\n1. Add\n2. List\n3. Search\n4. Exit\nChoice: ";
        cin >> choice;
        cin.ignore();
        if (choice == 1) {
            Contact c;
            cout << "Name: "; getline(cin, c.name);
            cout << "Phone: "; getline(cin, c.phone);
            contacts.push_back(c);
        } else if (choice == 2) {
            for (auto &c : contacts) cout << c.name << " - " << c.phone << "\n";
        } else if (choice == 3) {
            string n; cout << "Search name: "; getline(cin, n);
            for (auto &c : contacts)
                if (c.name.find(n) != string::npos)
                    cout << c.name << " - " << c.phone << "\n";
        } else if (choice == 4) break;
    }
    return 0;
}