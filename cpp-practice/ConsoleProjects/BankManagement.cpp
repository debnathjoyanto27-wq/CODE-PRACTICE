#include <iostream>
#include <fstream>
#include <string>
#include <iomanip>

using namespace std;

class BankAccount {
private:
    int accountNumber;
    string name;
    double balance;

public:
    void createAccount() {
        cout << "\nEnter Account Number: "; cin >> accountNumber;
        cout << "Enter Account Holder Name: "; cin.ignore(); getline(cin, name);
        cout << "Enter Initial Balance: "; cin >> balance;
        cout << "Account Created Successfully!\n";
    }

    void showAccount() const {
        cout << "\nAccount No: " << accountNumber << "\nName: " << name << "\nBalance: $" << fixed << setprecision(2) << balance << "\n";
    }

    int getAccountNumber() const { return accountNumber; }

    void deposit(double amount) {
        balance += amount;
        cout << "Deposited $" << amount << ". New Balance: $" << balance << "\n";
    }

    void withdraw(double amount) {
        if (amount > balance) {
            cout << "Insufficient Balance!\n";
        } else {
            balance -= amount;
            cout << "Withdrew $" << amount << ". New Balance: $" << balance << "\n";
        }
    }

    void saveToFile(ofstream &out) const {
        out << accountNumber << "\n" << name << "\n" << balance << "\n";
    }

    void loadFromFile(ifstream &in) {
        in >> accountNumber;
        in.ignore();
        getline(in, name);
        in >> balance;
    }
};

int main() {
    BankAccount acc;
    int choice;
    
    // ডেমো: সরাসরি একটি অ্যাকাউন্ট তৈরি করা হলো
    cout << "--- Welcome to Simple Bank ---\n";
    acc.createAccount();
    
    do {
        cout << "\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit\nChoice: ";
        cin >> choice;
        double amount;
        switch(choice) {
            case 1: cout << "Enter amount: "; cin >> amount; acc.deposit(amount); break;
            case 2: cout << "Enter amount: "; cin >> amount; acc.withdraw(amount); break;
            case 3: acc.showAccount(); break;
            case 4: cout << "Thank you!\n"; break;
            default: cout << "Invalid choice!\n";
        }
    } while (choice != 4);

    return 0;
}