#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Room {
    int number;
    bool occupied;
    string guest;
};

vector<Room> rooms;

void book() {
    int num; string name;
    cout << "Room number: "; cin >> num;
    cout << "Guest name: "; cin >> name;
    for (auto &r : rooms)
        if (r.number == num && !r.occupied) {
            r.occupied = true; r.guest = name;
            cout << "Booked!\n"; return;
        }
    cout << "Not available!\n";
}

void checkout() {
    int num; cout << "Room number: "; cin >> num;
    for (auto &r : rooms)
        if (r.number == num && r.occupied) {
            r.occupied = false; r.guest = "";
            cout << "Checked out!\n"; return;
        }
    cout << "Not found!\n";
}

int main() {
    for (int i = 1; i <= 5; i++) rooms.push_back({i, false, ""});
    int choice;
    while (true) {
        cout << "\n1. Book\n2. Checkout\n3. View\n4. Exit\nChoice: ";
        cin >> choice;
        if (choice == 1) book();
        else if (choice == 2) checkout();
        else if (choice == 3) {
            for (auto &r : rooms)
                cout << "Room " << r.number << ": " << (r.occupied ? r.guest : "Empty") << "\n";
        } else break;
    }
    return 0;
}