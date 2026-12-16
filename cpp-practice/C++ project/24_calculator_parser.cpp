#include <iostream>
#include <stack>
#include <string>
#include <cctype>
using namespace std;

int evaluate(string expr) {
    stack<int> nums;
    stack<char> ops;
    auto apply = [&]() {
        int b = nums.top(); nums.pop();
        int a = nums.top(); nums.pop();
        char op = ops.top(); ops.pop();
        if (op == '+') nums.push(a + b);
        else if (op == '-') nums.push(a - b);
        else if (op == '*') nums.push(a * b);
        else if (op == '/') nums.push(a / b);
    };
    for (char c : expr) {
        if (isdigit(c)) nums.push(c - '0');
        else if (c == '+' || c == '-' || c == '*' || c == '/') {
            while (!ops.empty() && ops.top() != '(' && 
                   ((c != '*' && c != '/') || (ops.top() == '*' || ops.top() == '/')))
                apply();
            ops.push(c);
        } else if (c == '(') ops.push(c);
        else if (c == ')') {
            while (ops.top() != '(') apply();
            ops.pop();
        }
    }
    while (!ops.empty()) apply();
    return nums.top();
}

int main() {
    cout << "=== Expression Calculator ===\n";
    cout << "Example: 3+4*2\n";
    string expr;
    while (true) {
        cout << "Expression (q to quit): ";
        cin >> expr;
        if (expr == "q") break;
        cout << "Result: " << evaluate(expr) << "\n";
    }
    return 0;
}