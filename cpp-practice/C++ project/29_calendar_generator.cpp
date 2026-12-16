#include <iostream>
#include <iomanip>
#include <ctime>
using namespace std;

bool isLeap(int y) { return (y%4==0 && y%100!=0) || (y%400==0); }

int daysInMonth(int m, int y) {
    int d[] = {31,28,31,30,31,30,31,31,30,31,30,31};
    if (m == 2 && isLeap(y)) return 29;
    return d[m-1];
}

int dayOfWeek(int d, int m, int y) {
    if (m < 3) { m += 12; y -= 1; }
    int k = y % 100, j = y / 100;
    return (d + 13*(m+1)/5 + k + k/4 + j/4 + 5*j) % 7;
}

int main() {
    int month, year;
    cout << "Month (1-12): "; cin >> month;
    cout << "Year: "; cin >> year;
    cout << "Su Mo Tu We Th Fr Sa\n";
    int start = dayOfWeek(1, month, year);
    for (int i = 0; i < start; i++) cout << "   ";
    int days = daysInMonth(month, year);
    for (int d = 1; d <= days; d++) {
        cout << setw(3) << d;
        if ((start + d) % 7 == 0) cout << "\n";
    }
    cout << "\n";
    return 0;
}