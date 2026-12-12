#include <iostream>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    string choices[] = {"Rock", "Paper", "Scissors"};
    int playerScore = 0, compScore = 0;
    while (playerScore < 3 && compScore < 3) {
        cout << "\n1=Rock, 2=Paper, 3=Scissors, 0=Quit: ";
        int p; cin >> p;
        if (p == 0) break;
        if (p < 1 || p > 3) { cout << "Invalid!\n"; continue; }
        int c = rand() % 3 + 1;
        cout << "You: " << choices[p-1] << " | Computer: " << choices[c-1] << "\n";
        if (p == c) cout << "Draw!\n";
        else if ((p == 1 && c == 3) || (p == 2 && c == 1) || (p == 3 && c == 2)) {
            cout << "You win this round!\n"; playerScore++;
        } else { cout << "Computer wins this round!\n"; compScore++; }
        cout << "Score: " << playerScore << " - " << compScore << "\n";
    }
    cout << (playerScore == 3 ? "You win the game!\n" : "Computer wins the game!\n");
    return 0;
}