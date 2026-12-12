#include <iostream>
#include <vector>
#include <conio.h>
#include <windows.h>
using namespace std;

const int W = 40, H = 20;
const int BRICK_ROWS = 4, BRICK_COLS = 10;
vector<vector<bool>> bricks(BRICK_ROWS, vector<bool>(BRICK_COLS, true));
int ballX = W/2, ballY = H-3, dx = 1, dy = -1;
int paddleX = W/2 - 2;
int score = 0;

void Draw() {
    system("cls");
    for (int y = 0; y < H; y++) {
        for (int x = 0; x < W; x++) {
            bool printed = false;
            if (y < BRICK_ROWS && x < BRICK_COLS * (W / BRICK_COLS) && bricks[y][x % BRICK_COLS]) {
                cout << "="; printed = true;
            }
            if (!printed && x == ballX && y == ballY) { cout << "O"; printed = true; }
            if (!printed && y == H-1 && x >= paddleX && x < paddleX + 5) { cout << "|"; printed = true; }
            if (!printed) cout << " ";
        }
        cout << "\n";
    }
    cout << "Score: " << score << "\n";
}

void Logic() {
    ballX += dx; ballY += dy;
    if (ballX <= 0 || ballX >= W-1) dx *= -1;
    if (ballY <= 0) dy *= -1;
    if (ballY == H-2 && ballX >= paddleX && ballX < paddleX + 5) dy = -1;
    if (ballY < BRICK_ROWS && bricks[ballY][ballX % BRICK_COLS]) {
        bricks[ballY][ballX % BRICK_COLS] = false;
        dy *= -1; score += 10;
    }
    if (ballY >= H) { cout << "Game Over! Score: " << score << "\n"; exit(0); }
}

int main() {
    while (true) {
        Draw();
        if (_kbhit()) {
            char c = _getch();
            if (c == 'a' && paddleX > 0) paddleX--;
            if (c == 'd' && paddleX < W-5) paddleX++;
        }
        Logic(); Sleep(60);
    }
}