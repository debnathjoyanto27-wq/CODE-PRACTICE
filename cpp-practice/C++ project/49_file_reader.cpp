#include <iostream>
#include <fstream>
#include <string>
using namespace std;

int main() {
    ofstream out("sample.txt");
    out << "Hello World\nLine 2\nLine 3\n";
    out.close();

    ifstream in("sample.txt");
    string line;
    cout << "File content:\n";
    while (getline(in, line)) cout << line << "\n";
    in.close();
    return 0;
}