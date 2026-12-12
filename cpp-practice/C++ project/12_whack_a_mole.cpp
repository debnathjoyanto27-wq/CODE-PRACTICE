#include <iostream>
#include <cstdlib>
#include <ctime>
#include <conio.h>
#include <windows.h>
using namespace std;

int main() {
    srand(time(0));
    int score = 0;
    for (int round = 0; round < 10; round++) {
        int molePos = rand() % 9;
        system("cls");
        cout << "Round " << round+1 << "/10 | Score: " << score << "\n";
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) cout << "\n";
            if (i == molePos) cout << " M ";
            else cout << " . ";
        }
        cout << "\n\nQuick! Type number (1-9): ";
        int input = -1;
        for (int t = 0; t < 10; t++) {
            if (_kbhit()) { input = _getch() - '1'; break; }
            Sleep(100);
        }
        if (input == molePos) { cout << "Hit!\n"; score += 10; }
        else cout << "Miss! Mole was at " << molePos+1 << ".\n";
        Sleep(800);
    }
    cout << "Final Score: " << score << "\n";
    return 0;
}