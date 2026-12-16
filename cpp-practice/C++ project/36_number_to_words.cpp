#include <iostream>
#include <string>
using namespace std;

string one[] = {"","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
string ten[] = {"","","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","Ninety"};
string teen[] = {"Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};

string convert(int n) {
    if (n == 0) return "Zero";
    if (n < 10) return one[n];
    if (n < 20) return teen[n-10];
    if (n < 100) return ten[n/10] + (n%10 ? " " + one[n%10] : "");
    if (n < 1000) return one[n/100] + " Hundred" + (n%100 ? " " + convert(n%100) : "");
    if (n < 100000) return convert(n/1000) + " Thousand" + (n%1000 ? " " + convert(n%1000) : "");
    return "Number too large";
}

int main() {
    int n;
    cout << "Number: "; cin >> n;
    cout << convert(n) << "\n";
    return 0;
}