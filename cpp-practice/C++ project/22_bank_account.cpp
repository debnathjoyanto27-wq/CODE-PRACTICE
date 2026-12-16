#include <iostream>
#include <vector>
#include <string>
using namespace std;

class Account {
public:
    int accNo;
    string name;
    double balance;
    Account(int n, string nm, double b) : accNo(n), name(nm), balance(b) {}
    virtual void showType() { cout << "Generic Account\n"; }
    void deposit(double amt) { balance += amt; }
    void withdraw(double amt) {
        if (amt <= balance) balance -= amt;
        else cout << "Insufficient funds!\n";
    }
};

class SavingsAccount : public Account {
public:
    SavingsAccount(int n, string nm, double b) : Account(n, nm, b) {}
    void showType() override { cout << "Savings Account\n"; }
};

class CurrentAccount : public Account {
public:
    CurrentAccount(int n, string nm, double b) : Account(n, nm, b) {}
    void showType() override { cout << "Current Account\n"; }
};

int main() {
    vector<Account*> accounts;
    accounts.push_back(new SavingsAccount(101, "Alice", 5000));
    accounts.push_back(new CurrentAccount(102, "Bob", 2000));

    for (auto a : accounts) {
        cout << "\nAccount: " << a->accNo << " - " << a->name << "\n";
        a->showType();
        cout << "Balance: $" << a->balance << "\n";
    }

    accounts[0]->deposit(1000);
    accounts[1]->withdraw(500);
    cout << "\nAfter transactions:\n";
    for (auto a : accounts)
        cout << a->name << ": $" << a->balance << "\n";

    for (auto a : accounts) delete a;
    return 0;
}