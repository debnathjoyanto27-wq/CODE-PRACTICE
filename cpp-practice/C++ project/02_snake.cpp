#include <iostream>
#include <deque>
#include <cstdlib>
#include <ctime>
#include <conio.h>
#include <windows.h>
using namespace std;

const int W = 20, H = 15;
bool gameOver;
int x, y, foodX, foodY, score;
deque<pair<int,int>> snake;
enum Direction { STOP = 0, LEFT, RIGHT, UP, DOWN };
Direction dir;

void Setup() {
    gameOver = false; dir = STOP;
    x = W/2; y = H/2;
    foodX = rand() % W; foodY = rand() % H;
    score = 0; snake.clear(); snake.push_front({x, y});
}

void Draw() {
    system("cls");
    for (int i = 0; i < W+2; i++) cout << "#";
    cout << "\n";
    for (int i = 0; i < H; i++) {
        for (int j = 0; j < W; j++) {
            if (j == 0) cout << "#";
            bool printed = false;
            for (auto &s : snake)
                if (s.first == j && s.second == i) { cout << "O"; printed = true; break; }
            if (!printed) {
                if (j == foodX && i == foodY) cout << "F";
                else cout << " ";
            }
            if (j == W-1) cout << "#";
        }
        cout << "\n";
    }
    for (int i = 0; i < W+2; i++) cout << "#";
    cout << "\nScore: " << score << "\n";
}

void Input() {
    if (_kbhit()) {
        switch (_getch()) {
            case 'a': dir = LEFT; break;
            case 'd': dir = RIGHT; break;
            case 'w': dir = UP; break;
            case 's': dir = DOWN; break;
            case 'x': gameOver = true; break;
        }
    }
}

void Logic() {
    pair<int,int> head = snake.front();
    switch (dir) {
        case LEFT: head.first--; break;
        case RIGHT: head.first++; break;
        case UP: head.second--; break;
        case DOWN: head.second++; break;
        default: return;
    }
    if (head.first < 0 || head.first >= W || head.second < 0 || head.second >= H) {
        gameOver = true; return;
    }
    for (auto &s : snake) if (s == head) { gameOver = true; return; }
    snake.push_front(head);
    if (head.first == foodX && head.second == foodY) {
        score += 10; foodX = rand() % W; foodY = rand() % H;
    } else snake.pop_back();
}

int main() {
    srand(time(0));
    Setup();
    while (!gameOver) { Draw(); Input(); Logic(); Sleep(100); }
    cout << "Game Over! Final Score: " << score << "\n";
    return 0;
}