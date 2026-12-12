#include <iostream>
#include <fstream>
#include <vector>
#include <string>

using namespace std;

void addTask() {
    string task;
    cout << "Enter new task: ";
    cin.ignore();
    getline(cin, task);
    ofstream file("tasks.txt", ios::app);
    file << task << endl;
    file.close();
    cout << "Task added!" << endl;
}

void viewTasks() {
    ifstream file("tasks.txt");
    string task;
    int i = 1;
    cout << "\n--- Your Tasks ---\n";
    while (getline(file, task)) {
        cout << i++ << ". " << task << endl;
    }
    file.close();
}

void clearTasks() {
    ofstream file("tasks.txt");
    file.close();
    cout << "All tasks cleared!" << endl;
}

int main() {
    int choice;
    do {
        cout << "\n1. Add Task\n2. View Tasks\n3. Clear Tasks\n4. Exit\nChoice: ";
        cin >> choice;
        switch(choice) {
            case 1: addTask(); break;
            case 2: viewTasks(); break;
            case 3: clearTasks(); break;
            case 4: cout << "Bye!" << endl; break;
            default: cout << "Invalid!" << endl;
        }
    } while (choice != 4);
    return 0;
}