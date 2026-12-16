#include <iostream>
#include <vector>
#include <string>
#include <iomanip>
using namespace std;

struct Employee {
    string name;
    double salary;
    double bonus;
};

int main() {
    vector<Employee> emps = {
        {"Alice", 5000, 500},
        {"Bob", 6000, 600},
        {"Charlie", 4000, 300}
    };
    double total = 0;
    cout << setw(15) << "Name" << setw(10) << "Salary" << setw(10) << "Bonus" << setw(10) << "Total\n";
    for (auto &e : emps) {
        double t = e.salary + e.bonus;
        total += t;
        cout << setw(15) << e.name << setw(10) << e.salary << setw(10) << e.bonus << setw(10) << t << "\n";
    }
    cout << "\nGrand Total: " << total << "\n";
    return 0;
}
