#include <iostream>
using namespace std;

class Stack {
    int arr[100], top;
public:
    Stack() : top(-1) {}
    void push(int x) { if (top < 99) arr[++top] = x; }
    int pop() { return top >= 0 ? arr[top--] : -1; }
    int peek() { return top >= 0 ? arr[top] : -1; }
    bool isEmpty() { return top == -1; }
};

int main() {
    Stack s;
    s.push(1); s.push(2); s.push(3);
    cout << "Pop: " << s.pop() << "\n";
    cout << "Peek: " << s.peek() << "\n";
    return 0;
}