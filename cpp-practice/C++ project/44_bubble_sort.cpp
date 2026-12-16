#include <iostream>
#include <vector>
using namespace std;

int main() {
    vector<int> arr = {5, 3, 8, 1, 9, 2};
    for (int i = 0; i < arr.size(); i++)
        for (int j = 0; j < arr.size()-i-1; j++)
            if (arr[j] > arr[j+1]) swap(arr[j], arr[j+1]);
    for (int x : arr) cout << x << " ";
    cout << "\n";
    return 0;
}