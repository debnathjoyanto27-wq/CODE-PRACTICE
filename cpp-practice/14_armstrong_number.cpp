#include <iostream>
#include <cmath>
using namespace std;
int main() {
    int n, original, remainder, result = 0, digits = 0;
    cout << "Enter a number: "; cin >> n;
    original = n;
    while (original != 0) { original /= 10; digits++; }
    original = n;
    while (original != 0) {
        remainder = original % 10;
        result += pow(remainder, digits);
        original /= 10;
    }
    if (result == n) cout << "Armstrong Number." << endl;
    else cout << "Not Armstrong." << endl;
    return 0;
}