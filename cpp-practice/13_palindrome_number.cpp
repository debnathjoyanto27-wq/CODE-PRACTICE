#include <iostream>
using namespace std;
int main() {
    int n, reversed = 0, original;
    cout << "Enter a number: "; cin >> n;
    original = n;
    while (n != 0) {
        int digit = n % 10;
        reversed = reversed * 10 + digit;
        n /= 10;
    }
    if (original == reversed) cout << "Palindrome." << endl;
    else cout << "Not Palindrome." << endl;
    return 0;
}