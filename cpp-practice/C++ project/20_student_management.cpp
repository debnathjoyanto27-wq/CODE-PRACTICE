#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Student {
    int id;
    string name;
    float marks;
};

vector<Student> students;

void addStudent() {
    Student s;
    cout << "ID: "; cin >> s.id;
    cout << "Name: "; cin >> s.name;
    cout << "Marks: "; cin >> s.marks;
    students.push_back(s);
    cout << "Student added!\n";
}

void viewStudents() {
    if (students.empty()) { cout << "No students.\n"; return; }
    cout << "\nID\tName\t\tMarks\n";
    for (auto &s : students)
        cout << s.id << "\t" << s.name << "\t\t" << s.marks << "\n";
}

void searchStudent() {
    int id;
    cout << "Search ID: "; cin >> id;
    for (auto &s : students)
        if (s.id == id) {
            cout << "Found: " << s.name << " | Marks: " << s.marks << "\n";
            return;
        }
    cout << "Not found!\n";
}

void deleteStudent() {
    int id;
    cout << "Delete ID: "; cin >> id;
    for (auto it = students.begin(); it != students.end(); ++it)
        if (it->id == id) {
            students.erase(it);
            cout << "Deleted!\n";
            return;
        }
    cout << "Not found!\n";
}

int main() {
    int choice;
    while (true) {
        cout << "\n1. Add\n2. View All\n3. Search\n4. Delete\n5. Exit\nChoice: ";
        cin >> choice;
        switch (choice) {
            case 1: addStudent(); break;
            case 2: viewStudents(); break;
            case 3: searchStudent(); break;
            case 4: deleteStudent(); break;
            case 5: return 0;
            default: cout << "Invalid!\n";
        }
    }
}