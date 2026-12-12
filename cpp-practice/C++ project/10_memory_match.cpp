#include <iostream>
#include <vector>
#include <algorithm>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    vector<char> cards;
    for (char c = 'A'; c <= 'H'; c++) { cards.push_back(c); cards.push_back(c); }
    random_shuffle(cards.begin(), cards.end());
    vector<bool> revealed(16, false);
    vector<bool> matched(16, false);
    int pairsFound = 0, moves = 0;

    while (pairsFound < 8) {
        for (int i = 0; i < 16; i++) {
            if (i % 4 == 0) cout << "\n";
            if (matched[i]) cout << cards[i] << " ";
            else if (revealed[i]) cout << cards[i] << " ";
            else cout << "# ";
        }
        cout << "\n\nTwo card indices (0-15): ";
        int a, b; cin >> a >> b;
        if (a == b || a < 0 || a > 15 || b < 0 || b > 15 || matched[a] || matched[b]) {
            cout << "Invalid!\n"; continue;
        }
        revealed[a] = revealed[b] = true; moves++;
        if (cards[a] == cards[b]) {
            cout << "Match!\n"; matched[a] = matched[b] = true; pairsFound++;
        } else {
            cout << "No match.\n"; revealed[a] = revealed[b] = false;
        }
    }
    cout << "You won in " << moves << " moves!\n";
    return 0;
}