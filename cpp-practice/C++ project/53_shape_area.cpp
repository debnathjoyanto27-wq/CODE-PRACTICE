#include <iostream>
#include <cmath>
using namespace std;

class Shape {
public:
    virtual double area() = 0;
    virtual void name() = 0;
};

class Circle : public Shape {
    double r;
public:
    Circle(double r) : r(r) {}
    double area() override { return M_PI * r * r; }
    void name() override { cout << "Circle\n"; }
};

class Rectangle : public Shape {
    double w, h;
public:
    Rectangle(double w, double h) : w(w), h(h) {}
    double area() override { return w * h; }
    void name() override { cout << "Rectangle\n"; }
};

class Triangle : public Shape {
    double b, h;
public:
    Triangle(double b, double h) : b(b), h(h) {}
    double area() override { return 0.5 * b * h; }
    void name() override { cout << "Triangle\n"; }
};

int main() {
    Shape* shapes[] = {new Circle(5), new Rectangle(4, 6), new Triangle(3, 4)};
    for (auto s : shapes) {
        s->name();
        cout << "Area: " << s->area() << "\n";
    }
    return 0;
}