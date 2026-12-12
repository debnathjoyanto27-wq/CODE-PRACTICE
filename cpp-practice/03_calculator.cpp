#include <iostream>
using namespace std;
int main() {
    double a, b;
    char op;
    cout << "Enter first number: "; cin >> a;
    cout << "Enter operator (+, -, *, /): "; cin >> op;
    cout << "Enter second number: "; cin >> b;
    switch(op) {
        case '+': cout << a + b << endl; break;
        case '-': cout << a - b << endl; break;
        case '*': cout << a * b << endl; break;
        case '/': cout << (b != 0 ? a / b : 0) << endl; break;
        default: cout << "Invalid operator" << endl;
    }
    return 0;
}