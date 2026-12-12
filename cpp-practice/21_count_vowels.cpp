#include <iostream>
#include <string>
using namespace std;
int main() {
    string str = "Programming";
    int count = 0;
    for (char c : str) {
        c = tolower(c);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') count++;
    }
    cout << "Vowels: " << count << endl;
    return 0;
}