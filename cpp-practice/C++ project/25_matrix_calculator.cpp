#include <iostream>
#include <vector>
using namespace std;

using Matrix = vector<vector<int>>;

Matrix add(Matrix a, Matrix b) {
    int n = a.size(), m = a[0].size();
    Matrix c(n, vector<int>(m));
    for (int i = 0; i < n; i++)
        for (int j = 0; j < m; j++)
            c[i][j] = a[i][j] + b[i][j];
    return c;
}

Matrix multiply(Matrix a, Matrix b) {
    int n = a.size(), k = a[0].size(), m = b[0].size();
    Matrix c(n, vector<int>(m, 0));
    for (int i = 0; i < n; i++)
        for (int j = 0; j < m; j++)
            for (int x = 0; x < k; x++)
                c[i][j] += a[i][x] * b[x][j];
    return c;
}

void print(Matrix m) {
    for (auto &row : m) {
        for (int x : row) cout << x << " ";
        cout << "\n";
    }
}

int main() {
    Matrix A = {{1,2},{3,4}};
    Matrix B = {{5,6},{7,8}};
    cout << "Matrix A:\n"; print(A);
    cout << "\nMatrix B:\n"; print(B);
    cout << "\nA + B:\n"; print(add(A, B));
    cout << "\nA * B:\n"; print(multiply(A, B));
    return 0;
}