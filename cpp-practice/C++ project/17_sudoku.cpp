#include <iostream>
#include <string>
using namespace std;

int grid[9][9];

bool isSafe(int row, int col, int num) {
    for (int i = 0; i < 9; i++)
        if (grid[row][i] == num || grid[i][col] == num) return false;
    int sr = (row/3)*3, sc = (col/3)*3;
    for (int i = 0; i < 3; i++)
        for (int j = 0; j < 3; j++)
            if (grid[sr+i][sc+j] == num) return false;
    return true;
}

bool solve() {
    for (int r = 0; r < 9; r++) {
        for (int c = 0; c < 9; c++) {
            if (grid[r][c] == 0) {
                for (int num = 1; num <= 9; num++) {
                    if (isSafe(r, c, num)) {
                        grid[r][c] = num;
                        if (solve()) return true;
                        grid[r][c] = 0;
                    }
                }
                return false;
            }
        }
    }
    return true;
}

void print() {
    for (int r = 0; r < 9; r++) {
        if (r % 3 == 0 && r != 0) cout << "------+-------+------\n";
        for (int c = 0; c < 9; c++) {
            if (c % 3 == 0 && c != 0) cout << "| ";
            cout << (grid[r][c] ? to_string(grid[r][c]) : ".") << " ";
        }
        cout << "\n";
    }
}

int main() {
    cout << "Enter 9x9 grid (0 for empty, 9 lines of 9 numbers):\n";
    for (int r = 0; r < 9; r++)
        for (int c = 0; c < 9; c++)
            cin >> grid[r][c];
    if (solve()) { cout << "\nSolution:\n"; print(); }
    else cout << "No solution!\n";
    return 0;
}