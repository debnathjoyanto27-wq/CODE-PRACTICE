#include <iostream>
#include <vector>
#include <iomanip>
#include <string>

using namespace std;

struct Student {
    string name;
    int roll;
    float marks;
};

int main() {
    vector<Student> students;
    int n;

    cout << "How many students? "; cin >> n;

    for (int i = 0; i < n; i++) {
        Student s;
        cout << "\nEnter Name: "; cin.ignore(); getline(cin, s.name);
        cout << "Enter Roll: "; cin >> s.roll;
        cout << "Enter Marks: "; cin >> s.marks;
        students.push_back(s);
    }

    cout << "\n--- Student Result Sheet ---\n";
    cout << left << setw(20) << "Name" << setw(10) << "Roll" << setw(10) << "Marks" << endl;
    cout << string(40, '-') << endl;

    for (const auto &s : students) {
        cout << left << setw(20) << s.name << setw(10) << s.roll << setw(10) << s.marks << endl;
    }

    return 0;
}