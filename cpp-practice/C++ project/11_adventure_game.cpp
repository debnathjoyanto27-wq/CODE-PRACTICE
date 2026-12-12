#include <iostream>
#include <string>
using namespace std;

void room1() {
    cout << "\nYou are in a dark cave. Left (l) or Right (r)? ";
    char c; cin >> c;
    if (c == 'l') cout << "You found a gold coin! You win!\n";
    else if (c == 'r') cout << "A monster eats you! Game Over.\n";
    else room1();
}

int main() {
    cout << "=== Adventure Game ===\nYou are lost in a forest.\n";
    room1();
    return 0;
}