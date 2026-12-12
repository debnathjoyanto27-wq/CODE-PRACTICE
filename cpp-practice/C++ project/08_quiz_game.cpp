#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Question {
    string text;
    vector<string> options;
    int correct;
};

int main() {
    vector<Question> quiz = {
        {"Who created C++?", {"Dennis Ritchie", "Bjarne Stroustrup", "James Gosling", "Guido van Rossum"}, 1},
        {"C++ file extension?", {".c", ".cpp", ".java", ".py"}, 1},
        {"Which is a loop?", {"if", "switch", "for", "return"}, 2},
        {"cout is in which header?", {"stdio.h", "iostream", "string", "vector"}, 1}
    };
    int score = 0;
    for (int i = 0; i < quiz.size(); i++) {
        cout << "\nQ" << i+1 << ": " << quiz[i].text << "\n";
        for (int j = 0; j < 4; j++) cout << "  " << j+1 << ". " << quiz[i].options[j] << "\n";
        int ans; cout << "Your answer (1-4): "; cin >> ans;
        if (ans - 1 == quiz[i].correct) { cout << "Correct!\n"; score++; }
        else cout << "Wrong! Correct: " << quiz[i].options[quiz[i].correct] << "\n";
    }
    cout << "\nFinal Score: " << score << "/" << quiz.size() << "\n";
    return 0;
}