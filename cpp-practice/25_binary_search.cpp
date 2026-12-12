#include <iostream>
using namespace std;
int main() {
    int arr[] = {10, 20, 30, 40, 50, 60};
    int target = 40;
    int n = sizeof(arr) / sizeof(arr[0]);
    int left = 0, right = n - 1, found = -1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) { found = mid; break; }
        else if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    if (found != -1) cout << "Found at index: " << found << endl;
    else cout << "Not found." << endl;
    return 0;
}