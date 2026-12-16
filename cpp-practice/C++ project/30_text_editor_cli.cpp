#include <iostream>
#include <fstream>
#include <string>
using namespace std;

int main() {
    string filename;
    cout << "File to open (or create): "; cin >> filename;
    cin.ignore();

    ifstream in(filename);
    string line;
    cout << "\n--- Current Content ---\n";
    while (getline(in, line)) cout << line << "\n";
    in.close();

    cout << "\n--- Enter new lines (empty line to finish) ---\n";
    ofstream out(filename, ios::app);
    while (true) {
        getline(cin, line);
        if (line.empty()) break;
        out << line << "\n";
    }
    out.close();
    cout << "Saved!\n";
    return 0;
}