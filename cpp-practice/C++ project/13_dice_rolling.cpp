#include <iostream>
#include <cstdlib>
#include <ctime>
using namespace std;

int roll() { return rand() % 6 + 1; }

int main() {
    srand(time(0));
    cout << "=== Dice Simulator ===\n";
    char again = 'y';
    while (again == 'y' || again == 'Y') {
        cout << "\nHow many dice? "; int n; cin >> n;
        int total = 0;
        for (int i = 0; i < n; i++) {
            int r = roll();
            cout << "Dice " << i+1 << ": " << r << "\n";
            total += r;
        }
        cout << "Total: " << total << "\nAgain? (y/n): "; cin >> again;
    }
    return 0;
}