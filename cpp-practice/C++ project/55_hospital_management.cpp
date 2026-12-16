#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Patient {
    int id;
    string name;
    string disease;
};

vector<Patient> patients;

void add() {
    Patient p;
    cout << "ID: "; cin >> p.id;
    cout << "Name: "; cin >> p.name;
    cout << "Disease: "; cin >> p.disease;
    patients.push_back(p);
}

void list() {
    for (auto &p : patients)
        cout << p.id << " | " << p.name << " | " << p.disease << "\n";
}

int main() {
    int choice;
    while (true) {
        cout << "\n1. Add\n2. List\n3. Exit\nChoice: ";
        cin >> choice;
        if (choice == 1) add();
        else if (choice == 2) list();
        else break;
    }
    return 0;
}