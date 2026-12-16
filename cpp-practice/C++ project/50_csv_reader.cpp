#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <string>
using namespace std;

int main() {
    ifstream in("data.csv");
    if (!in) { cout << "No file\n"; return 0; }
    string line;
    while (getline(in, line)) {
        stringstream ss(line);
        string cell;
        while (getline(ss, cell, ',')) cout << cell << " | ";
        cout << "\n";
    }
    return 0;
}