#include <iostream>
#include <string>
using namespace std;

string encrypt(string s, int shift) {
    for (char &c : s) {
        if (isupper(c)) c = (c - 'A' + shift) % 26 + 'A';
        else if (islower(c)) c = (c - 'a' + shift) % 26 + 'a';
    }
    return s;
}

string decrypt(string s, int shift) {
    return encrypt(s, 26 - shift);
}

int main() {
    string text; int shift;
    cout << "Text: "; getline(cin, text);
    cout << "Shift (1-25): "; cin >> shift;
    string enc = encrypt(text, shift);
    cout << "Encrypted: " << enc << "\n";
    cout << "Decrypted: " << decrypt(enc, shift) << "\n";
    return 0;
}