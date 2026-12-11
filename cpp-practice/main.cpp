#include <iostream>
using namespace std;

int main()
{
    int total = 0;
    for (int i = 1; i <= 3; i++)
    {
        total = total + i;
    }
    cout << "Total = " << total << endl;
    return 0;
}