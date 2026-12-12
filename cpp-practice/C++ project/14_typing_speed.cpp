#include <iostream>
#include <string>
#include <chrono>
using namespace std;
using namespace chrono;

int main() {
    string sentence = "The quick brown fox jumps over the lazy dog";
    cout << "Type this sentence:\n" << sentence << "\n\nPress Enter when ready...";
    cin.get();
    auto start = high_resolution_clock::now();
    string input;
    getline(cin, input);
    auto end = high_resolution_clock::now();
    double seconds = duration<double>(end - start).count();
    int correct = 0;
    for (int i = 0; i < min((int)input.size(), (int)sentence.size()); i++)
        if (input[i] == sentence[i]) correct++;
    double wpm = (correct / 5.0) / (seconds / 60.0);
    cout << "\nTime: " << seconds << " sec\n";
    cout << "Correct chars: " << correct << "/" << sentence.size() << "\n";
    cout << "WPM: " << wpm << "\n";
    return 0;
}