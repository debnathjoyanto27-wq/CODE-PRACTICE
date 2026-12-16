#include <iostream>
#include <vector>
using namespace std;

int main() {
    const int N = 5;
    vector<vector<char>> grid(N, vector<char>(N, '.'));
    grid[2][2] = 'S'; // ship
    int tries = 0, hits = 0;
    while (tries < 10 && hits < 1) {
        int r, c;
        cout << "Attack (row col): "; cin >> r >> c;
        tries++;
        if (grid[r][c] == 'S') { cout << "HIT!\n"; hits++; }
        else cout << "MISS!\n";
    }
    cout << (hits ? "You sank the ship!\n" : "Out of tries!\n");
    return 0;
}