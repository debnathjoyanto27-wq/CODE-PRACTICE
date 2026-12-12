#include <iostream>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    int heads = 0, tails = 0;
    cout << "How many tosses? "; int n; cin >> n;
    for (int i = 0; i < n; i++) {
        if (rand() % 2 == 0) { cout << "Heads\n"; heads++; }
        else { cout << "Tails\n"; tails++; }
    }
    cout << "\nHeads: " << heads << " | Tails: " << tails << "\n";
    return 0;
}