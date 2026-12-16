#include <iostream>
using namespace std;

struct Node {
    int data;
    Node* next;
    Node(int d) : data(d), next(nullptr) {}
};

class LinkedList {
    Node* head;
public:
    LinkedList() : head(nullptr) {}
    void insert(int d) {
        Node* n = new Node(d);
        if (!head) head = n;
        else { Node* t = head; while (t->next) t = t->next; t->next = n; }
    }
    void display() {
        Node* t = head;
        while (t) { cout << t->data << " -> "; t = t->next; }
        cout << "NULL\n";
    }
    void remove(int d) {
        if (!head) return;
        if (head->data == d) { Node* tmp = head; head = head->next; delete tmp; return; }
        Node* t = head;
        while (t->next && t->next->data != d) t = t->next;
        if (t->next) { Node* tmp = t->next; t->next = tmp->next; delete tmp; }
    }
};

int main() {
    LinkedList ll;
    ll.insert(10); ll.insert(20); ll.insert(30);
    ll.display();
    ll.remove(20);
    ll.display();
    return 0;
}