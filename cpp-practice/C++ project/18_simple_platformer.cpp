#include <iostream>
#include <conio.h>
#include <windows.h>
using namespace std;

const int W = 40, H = 15;
int playerX = 5, playerY = H - 3;
int groundY = H - 2;
int velocityY = 0;
bool jumping = false;

void Draw() {
    system("cls");
    for (int y = 0; y < H; y++) {
        for (int x = 0; x < W; x++) {
            if (x == playerX && y == playerY) cout << "O";
            else if (y == groundY) cout << "=";
            else cout << " ";
        }
        cout << "\n";
    }
    cout << "A/D = move, Space = jump, Q = quit\n";
}

int main() {
    while (true) {
        Draw();
        if (_kbhit()) {
            char c = _getch();
            if (c == 'q') break;
            if (c == 'a' && playerX > 0) playerX--;
            if (c == 'd' && playerX < W-1) playerX++;
            if (c == ' ' && !jumping) { jumping = true; velocityY = -3; }
        }
        if (jumping) {
            playerY += velocityY;
            velocityY++;
            if (playerY >= groundY - 1) {
                playerY = groundY - 1;
                jumping = false;
                velocityY = 0;
            }
        }
        Sleep(80);
    }
    return 0;
}