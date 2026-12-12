#include <iostream>
#include <fstream>
#include <string>
#include <vector>

using namespace std;

void addContact() {
    string name, phone;
    cout << "Enter Name: "; cin.ignore(); getline(cin, name);
    cout << "Enter Phone: "; getline(cin, phone);
    ofstream file("contacts.txt", ios::app);
    file << name << "," << phone << endl;
    file.close();
    cout << "Contact Saved!\n";
}

void viewContacts() {
    ifstream file("contacts.txt");
    string line;
    cout << "\n--- Contact List ---\n";
    while (getline(file, line)) {
        cout << line << endl;
    }
    file.close();
}

int main() {
    int choice;
    do {
        cout << "\n1. Add Contact\n2. View Contacts\n3. Exit\nChoice: ";
        cin >> choice;
        if (choice == 1) addContact();
        else if (choice == 2) viewContacts();
    } while (choice != 3);
    return 0;
}