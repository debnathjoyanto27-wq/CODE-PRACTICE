#include <iostream>
#include <string>
using namespace std;
int main() {
    string str = "madam";
    bool isPalindrome = true;
    int len = str.length();
    for (int i = 0; i < len / 2; i++) {
        if (str[i] != str[len - 1 - i]) { isPalindrome = false; break; }
    }
    if (isPalindrome) cout << str << " is Palindrome." << endl;
    else cout << str << " is not Palindrome." << endl;
    return 0;
}