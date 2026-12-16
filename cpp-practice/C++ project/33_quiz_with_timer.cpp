#include <iostream>
#include <chrono>
#include <string>
#include <thread>
using namespace std;
using namespace chrono;

int main() {
    string question = "What is the capital of Bangladesh? (a) Dhaka (b) Delhi (c) Kabul";
    cout << "You have 10 seconds!\n" << question << "\nAnswer: ";

    string ans;
    auto start = high_resolution_clock::now();
    thread t([&]() {
        cin >> ans;
    });
    // wait up to 10 sec
    this_thread::sleep_for(seconds(10));
    auto end = high_resolution_clock::now();
    double sec = duration<double>(end - start).count();
    // (Simplified: real implementation would use proper timeout)
    cout << "\nTime: " << sec << " sec\n";
    cout << (ans == "a" ? "Correct!\n" : "Wrong!\n");
    return 0;
}