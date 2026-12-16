#include <iostream>
#include <vector>
using namespace std;

int main() {
    const int R = 6, C = 7;
    vector<vector<char>> grid(R, vector<char>(C, '.'));
    char player = 'X';
    for (int move = 0; move < R * C; move++) {
        for (auto &row : grid) {
            for (char c : row) cout << c << " ";
            cout << "\n";
        }
        cout << "Player " << player << ", drop column (0-6): ";
        int col; cin >> col;
        if (col < 0 || col >= C) continue;
        int row = R - 1;
        while (row >= 0 && grid[row][col] != '.') row--;
        if (row < 0) continue;
        grid[row][col] = player;
        player = (player == 'X') ? 'O' : 'X';
    }
    return 0;
}