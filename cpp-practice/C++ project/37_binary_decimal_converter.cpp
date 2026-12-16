#include <iostream>
#include <bitset>
#include <string>
using namespace std;

int main() {
    int choice;
    cout << "1. Decimal to Binary\n2. Binary to Decimal\nChoice: ";
    cin >> choice;
    if (choice == 1) {
        int n; cout << "Decimal: "; cin >> n;
        cout << "Binary: " << bitset<16>(n) << "\n";
    } else {
        string s; cout << "Binary: "; cin >> s;
        int n = stoi(s, nullptr, 2);
        cout << "Decimal: " << n << "\n";
    }
    return 0;
}