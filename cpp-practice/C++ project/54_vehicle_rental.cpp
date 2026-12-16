#include <iostream>
#include <vector>
#include <string>
using namespace std;

class Vehicle {
public:
    string name;
    double ratePerDay;
    Vehicle(string n, double r) : name(n), ratePerDay(r) {}
    virtual double rent(int days) { return ratePerDay * days; }
};

class Car : public Vehicle {
public:
    Car(string n, double r) : Vehicle(n, r) {}
    double rent(int days) override { return ratePerDay * days * 1.1; }
};

class Bike : public Vehicle {
public:
    Bike(string n, double r) : Vehicle(n, r) {}
    double rent(int days) override { return ratePerDay * days; }
};

int main() {
    vector<Vehicle*> v = {new Car("Sedan", 50), new Bike("Honda", 20)};
    for (auto x : v)
        cout << x->name << " for 3 days: $" << x->rent(3) << "\n";
    return 0;
}