#include <iostream>
#include <conio.h>
#include <windows.h>
using namespace std;

const int W = 40, H = 20;
int ballX = W/2, ballY = H/2, ballDirX = 1, ballDirY = 1;
int paddle1Y = H/2 - 2, paddle2Y = H/2 - 2;
const int PADDLE_H = 4;
int score1 = 0, score2 = 0;

void Draw() {
    system("cls");
    for (int i = 0; i < W+2; i++) cout << "#";
    cout << "\n";
    for (int y = 0; y < H; y++) {
        for (int x = 0; x < W; x++) {
            if (x == 0) cout << "#";
            if (x == 2 && y >= paddle1Y && y < paddle1Y + PADDLE_H) cout << "|";
            else if (x == W-3 && y >= paddle2Y && y < paddle2Y + PADDLE_H) cout << "|";
            else if (x == ballX && y == ballY) cout << "O";
            else cout << " ";
            if (x == W-1) cout << "#";
        }
        cout << "\n";
    }
    for (int i = 0; i < W+2; i++) cout << "#";
    cout << "\nScore: " << score1 << " - " << score2 << "\n";
}

void Input() {
    if (_kbhit()) {
        char c = _getch();
        if (c == 'w' && paddle1Y > 0) paddle1Y--;
        if (c == 's' && paddle1Y < H - PADDLE_H) paddle1Y++;
        if (c == 'i' && paddle2Y > 0) paddle2Y--;
        if (c == 'k' && paddle2Y < H - PADDLE_H) paddle2Y++;
    }
}

void Logic() {
    ballX += ballDirX; ballY += ballDirY;
    if (ballY <= 0 || ballY >= H-1) ballDirY *= -1;
    if (ballX == 3 && ballY >= paddle1Y && ballY < paddle1Y + PADDLE_H) ballDirX = 1;
    if (ballX == W-4 && ballY >= paddle2Y && ballY < paddle2Y + PADDLE_H) ballDirX = -1;
    if (ballX <= 0) { score2++; ballX = W/2; ballY = H/2; ballDirX = 1; }
    if (ballX >= W-1) { score1++; ballX = W/2; ballY = H/2; ballDirX = -1; }
}

int main() {
    while (true) { Draw(); Input(); Logic(); Sleep(80); }
    return 0;
}