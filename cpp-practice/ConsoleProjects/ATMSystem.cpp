#include <iostream>
using namespace std;

int main() {
    int pin = 1234;
    double balance = 5000.0;
    int enteredPin;
    int choice;

    cout << "Welcome to C++ ATM\n";
    cout << "Enter your 4-digit PIN: ";
    cin >> enteredPin;

    if (enteredPin != pin) {
        cout << "Invalid PIN! Exiting...\n";
        return 0;
    }

    do {
        cout << "\n1. Check Balance\n2. Withdraw\n3. Deposit\n4. Exit\nChoice: ";
        cin >> choice;
        
        switch (choice) {
            case 1: 
                cout << "Your Balance: $" << balance << "\n"; 
                break;
            case 2: {
                double amount;
                cout << "Enter amount to withdraw: "; cin >> amount;
                if (amount > balance) cout << "Insufficient funds!\n";
                else { balance -= amount; cout << "Withdrew $" << amount << ". New Balance: $" << balance << "\n"; }
                break;
            }
            case 3: {
                double amount;
                cout << "Enter amount to deposit: "; cin >> amount;
                balance += amount;
                cout << "Deposited $" << amount << ". New Balance: $" << balance << "\n";
                break;
            }
            case 4: cout << "Thank you! Have a nice day.\n"; break;
            default: cout << "Invalid choice!\n";
        }
    } while (choice != 4);

    return 0;
}