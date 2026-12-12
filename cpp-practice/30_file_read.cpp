#include <iostream>
#include <fstream>
#include <string>
using namespace std;
int main() {
    ifstream file("output.txt");
    string line;
    if (file.is_open()) {
        while (getline(file, line)) {
            cout << line << endl;
        }
        file.close();
    } else {
        cout << "File not found. Run 29_file_write.cpp first." << endl;
    }
    return 0;
}