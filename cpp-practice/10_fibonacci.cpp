#include <iostream>
using namespace std;
int main() {
    int n, a = 0, b = 1;
    cout << "Enter number of terms: "; cin >> n;
    cout << "Fibonacci: " << a << ", " << b;
    for (int i = 2; i < n; i++) {
        int c = a + b;
        cout << ", " << c;
        a = b; b = c;
    }
    cout << endl;
    return 0;
}