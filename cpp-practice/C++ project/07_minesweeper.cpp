#include <iostream>
#include <vector>
#include <cstdlib>
#include <ctime>
using namespace std;

const int SIZE = 9;
const int MINES = 10;
vector<vector<char>> board(SIZE, vector<char>(SIZE, '0'));
vector<vector<bool>> revealed(SIZE, vector<bool>(SIZE, false));

void placeMines() {
    int placed = 0;
    while (placed < MINES) {
        int r = rand() % SIZE, c = rand() % SIZE;
        if (board[r][c] != '*') { board[r][c] = '*'; placed++; }
    }
    for (int r = 0; r < SIZE; r++)
        for (int c = 0; c < SIZE; c++) {
            if (board[r][c] == '*') continue;
            int count = 0;
            for (int dr = -1; dr <= 1; dr++)
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r+dr, nc = c+dc;
                    if (nr>=0 && nr<SIZE && nc>=0 && nc<SIZE && board[nr][nc]=='*') count++;
                }
            board[r][c] = '0' + count;
        }
}

void draw() {
    cout << "   ";
    for (int c = 0; c < SIZE; c++) cout << c << " ";
    cout << "\n";
    for (int r = 0; r < SIZE; r++) {
        cout << r << "  ";
        for (int c = 0; c < SIZE; c++)
            cout << (revealed[r][c] ? board[r][c] : '#') << " ";
        cout << "\n";
    }
}

int main() {
    srand(time(0));
    placeMines();
    int r, c;
    while (true) {
        draw();
        cout << "Row and Col: "; cin >> r >> c;
        if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) { cout << "Invalid!\n"; continue; }
        if (board[r][c] == '*') { cout << "BOOM! Game Over.\n"; break; }
        revealed[r][c] = true;
    }
    return 0;
}