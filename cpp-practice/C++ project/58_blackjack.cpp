#include <iostream>
#include <cstdlib>
#include <ctime>
using namespace std;

int drawCard() { return rand() % 10 + 1; }

int main() {
    srand(time(0));
    int player = drawCard() + drawCard();
    int dealer = drawCard() + drawCard();
    cout << "Your cards: " << player << "\n";
    cout << "Dealer shows: " << dealer << "\n";

    char choice;
    while (player < 21) {
        cout << "Hit (h) or Stand (s)? "; cin >> choice;
        if (choice == 'h') {
            player += drawCard();
            cout << "Your total: " << player << "\n";
        } else break;
    }
    if (player > 21) cout << "Bust! You lose!\n";
    else if (dealer > 21 || player > dealer) cout << "You win!\n";
    else cout << "Dealer wins!\n";
    return 0;
}