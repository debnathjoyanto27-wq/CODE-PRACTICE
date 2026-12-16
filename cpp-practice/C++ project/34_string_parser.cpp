#include <iostream>
#include <sstream>
#include <vector>
#include <string>
using namespace std;

int main() {
    string line;
    cout << "Enter a line (comma-separated): ";
    getline(cin, line);
    vector<string> tokens;
    stringstream ss(line);
    string token;
    while (getline(ss, token, ','))
        tokens.push_back(token);
    cout << "Parsed tokens:\n";
    for (auto &t : tokens) cout << "- " << t << "\n";
    return 0;
}