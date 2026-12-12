#include <iostream>
#include <string>
#include <vector>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    vector<string> words = {"apple", "banana", "computer", "programming", "hangman"};
    string word = words[rand() % words.size()];
    string guessed(word.size(), '_');
    int lives = 6;
    vector<char> used;

    while (lives > 0 && guessed != word) {
        cout << "\nWord: " << guessed << " | Lives: " << lives << "\nUsed: ";
        for (char c : used) cout << c << " ";
        cout << "\nGuess a letter: ";
        char ch; cin >> ch;
        bool already = false;
        for (char c : used) if (c == ch) already = true;
        if (already) { cout << "Already used!\n"; continue; }
        used.push_back(ch);
        bool found = false;
        for (int i = 0; i < word.size(); i++) {
            if (word[i] == ch) { guessed[i] = ch; found = true; }
        }
        if (!found) { lives--; cout << "Wrong guess!\n"; }
    }
    if (guessed == word) cout << "\nYou win! Word: " << word << "\n";
    else cout << "\nYou lose! Word was: " << word << "\n";
    return 0;
}