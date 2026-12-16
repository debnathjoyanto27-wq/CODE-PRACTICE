#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Product {
    int id;
    string name;
    int qty;
    double price;
};

vector<Product> inventory;

void add() {
    Product p;
    cout << "ID: "; cin >> p.id;
    cout << "Name: "; cin >> p.name;
    cout << "Qty: "; cin >> p.qty;
    cout << "Price: "; cin >> p.price;
    inventory.push_back(p);
}

void list() {
    for (auto &p : inventory)
        cout << p.id << ". " << p.name << " | Qty: " << p.qty << " | $" << p.price << "\n";
}

int main() {
    int choice;
    while (true) {
        cout << "\n1. Add Product\n2. List\n3. Exit\nChoice: ";
        cin >> choice;
        if (choice == 1) add();
        else if (choice == 2) list();
        else break;
    }
    return 0;
}