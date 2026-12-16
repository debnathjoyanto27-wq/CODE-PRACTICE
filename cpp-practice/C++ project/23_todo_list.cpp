#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Task {
    string title;
    bool done;
};

int main() {
    vector<Task> tasks;
    int choice;
    while (true) {
        cout << "\n1. Add Task\n2. View Tasks\n3. Mark Done\n4. Delete\n5. Exit\nChoice: ";
        cin >> choice;
        cin.ignore();
        if (choice == 1) {
            string t; cout << "Task: "; getline(cin, t);
            tasks.push_back({t, false});
        } else if (choice == 2) {
            for (int i = 0; i < tasks.size(); i++)
                cout << i+1 << ". [" << (tasks[i].done ? "x" : " ") << "] " << tasks[i].title << "\n";
        } else if (choice == 3) {
            int i; cout << "Task #: "; cin >> i;
            if (i >= 1 && i <= tasks.size()) tasks[i-1].done = true;
        } else if (choice == 4) {
            int i; cout << "Task #: "; cin >> i;
            if (i >= 1 && i <= tasks.size()) tasks.erase(tasks.begin() + i - 1);
        } else if (choice == 5) break;
    }
    return 0;
}