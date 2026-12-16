#include <iostream>
#include <vector>
using namespace std;

int N = 8;
vector<vector<int>> board;
int solutions = 0;

bool isSafe(int r, int c) {
    for (int i = 0; i < r; i++)
        for (int j = 0; j < N; j++)
            if (board[i][j] && (j == c || abs(i-r) == abs(j-c))) return false;
    return true;
}

void solve(int r) {
    if (r == N) { solutions++; return; }
    for (int c = 0; c < N; c++) {
        if (isSafe(r, c)) {
            board[r][c] = 1;
            solve(r+1);
            board[r][c] = 0;
        }
    }
}

int main() {
    board.assign(N, vector<int>(N, 0));
    solve(0);
    cout << "Solutions for " << N << " queens: " << solutions << "\n";
    return 0;
}