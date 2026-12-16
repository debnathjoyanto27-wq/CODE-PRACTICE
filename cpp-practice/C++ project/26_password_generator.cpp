#include <iostream>
#include <string>
#include <cstdlib>
#include <ctime>
using namespace std;

string generate(int len, bool useSymbols, bool useNumbers) {
    string chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    if (useNumbers) chars += "0123456789";
    if (useSymbols) chars += "!@#$%^&*()";
    string pass;
    for (int i = 0; i < len; i++)
        pass += chars[rand() % chars.size()];
    return pass;
}

int main() {
    srand(time(0));
    int len;
    cout << "Password length: "; cin >> len;
    cout << "Include symbols (1/0): "; int s; cin >> s;
    cout << "Include numbers (1/0): "; int n; cin >> n;
    cout << "Generated: " << generate(len, s, n) << "\n";
    return 0;
}