#include <iostream>
using namespace std;

class Queue {
    int arr[100], front, rear;
public:
    Queue() : front(0), rear(-1) {}
    void enqueue(int x) { if (rear < 99) arr[++rear] = x; }
    int dequeue() { return front <= rear ? arr[front++] : -1; }
    bool isEmpty() { return front > rear; }
};

int main() {
    Queue q;
    q.enqueue(10); q.enqueue(20); q.enqueue(30);
    cout << "Dequeue: " << q.dequeue() << "\n";
    cout << "Dequeue: " << q.dequeue() << "\n";
    return 0;
}