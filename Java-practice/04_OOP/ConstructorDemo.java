class Car {
    String brand;
    int year;

    Car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void show() {
        System.out.println(brand + " - " + year);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Car c1 = new Car("Toyota", 2022);
        c1.show();
    }
}