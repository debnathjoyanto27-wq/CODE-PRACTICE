#include <iostream>
#include <vector>
using namespace std;

int main() {
    int n;
    cout << "Sieve up to: "; cin >> n;
    vector<bool> prime(n+1, true);
    prime[0] = prime[1] = false;
    for (int i = 2; i*i <= n; i++)
        if (prime[i])
            for (int j = i*i; j <= n; j += i)
                prime[j] = false;
    cout << "Primes:\n";
    for (int i = 2; i <= n; i++)
        if (prime[i]) cout << i << " ";
    cout << "\n";
    return 0;
}