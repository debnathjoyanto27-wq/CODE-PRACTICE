#include <iostream>
#include <iomanip>
#include <vector>
#include <string>
using namespace std;

struct Item {
    string name;
    int qty;
    double price;
};

int main() {
    vector<Item> items;
    int n;
    cout << "Number of items: "; cin >> n;
    for (int i = 0; i < n; i++) {
        Item it;
        cout << "\nItem " << i+1 << "\nName: "; cin >> it.name;
        cout << "Quantity: "; cin >> it.qty;
        cout << "Price: "; cin >> it.price;
        items.push_back(it);
    }
    double total = 0;
    cout << "\n" << setw(15) << "Item" << setw(10) << "Qty" << setw(10) << "Price" << setw(10) << "Subtotal\n";
    for (auto &it : items) {
        double sub = it.qty * it.price;
        total += sub;
        cout << setw(15) << it.name << setw(10) << it.qty 
             << setw(10) << fixed << setprecision(2) << it.price << setw(10) << sub << "\n";
    }
    cout << "\nTotal: $" << total << "\n";
    return 0;
}