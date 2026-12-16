#include <iostream>
#include <vector>
#include <string>
#include <map>
#include <cstdlib>
#include <ctime>
using namespace std;

int main() {
    srand(time(0));
    map<string, vector<string>> words = {
        {"Animals", {"elephant", "tiger", "giraffe", "penguin"}},
        {"Fruits", {"apple", "banana", "mango", "orange"}},
        {"Countries", {"bangladesh", "canada", "brazil", "india"}}
    };
    vector<string> cats;
    for (auto &p : words) cats.push_back(p.first);
    string cat = cats[rand() % cats.size()];
    string word = words[cat][rand() % words[cat].size()];
    string guessed(word.size(), '_');
    int lives = 6;
    vector<char> used;

    cout << "Category: " << cat << "\n";
    while (lives > 0 && guessed != word) {
        cout << "\n" << guessed << " | Lives: " << lives << "\nGuess: ";
        char ch; cin >> ch;
        bool already = false;
        for (char c : used) if (c == ch) already = true;
        if (already) { cout << "Used!\n"; continue; }
        used.push_back(ch);
        bool found = false;
        for (int i = 0; i < word.size(); i++)
            if (word[i] == ch) { guessed[i] = ch; found = true; }
        if (!found) lives--;
    }
    cout << (guessed == word ? "You win! " : "You lose! ") << "Word: " << word << "\n";
    return 0;
}