#include <iostream>
#include <iomanip>
using namespace std;

class ATM {
    double balance;
public:
    ATM(double b) : balance(b) {}
    void checkBalance() {
        cout << "Current Balance: $" << fixed << setprecision(2) << balance << "\n";
    }
    void deposit(double amt) {
        if (amt <= 0) { cout << "Invalid amount!\n"; return; }
        balance += amt;
        cout << "Deposited: $" << amt << "\nNew Balance: $" << balance << "\n";
    }
    void withdraw(double amt) {
        if (amt <= 0) { cout << "Invalid amount!\n"; return; }
        if (amt > balance) { cout << "Insufficient funds!\n"; return; }
        balance -= amt;
        cout << "Withdrawn: $" << amt << "\nNew Balance: $" << balance << "\n";
    }
};

int main() {
    ATM atm(1000.0);
    int choice;
    double amount;
    cout << "=== ATM Simulation ===\n";
    while (true) {
        cout << "\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Exit\nChoice: ";
        cin >> choice;
        switch (choice) {
            case 1: atm.checkBalance(); break;
            case 2:
                cout << "Amount: "; cin >> amount;
                atm.deposit(amount); break;
            case 3:
                cout << "Amount: "; cin >> amount;
                atm.withdraw(amount); break;
            case 4: cout << "Thank you!\n"; return 0;
            default: cout << "Invalid choice!\n";
        }
    }
}