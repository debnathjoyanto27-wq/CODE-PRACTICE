class Data {
    int value;
}

public class PassByDemo {
    static void changePrimitive(int x) {
        x = 100;
    }

    static void changeObject(Data d) {
        d.value = 100;
    }

    public static void main(String[] args) {
        int num = 10;
        changePrimitive(num);
        System.out.println("After primitive change: " + num); // 10

        Data d = new Data();
        d.value = 10;
        changeObject(d);
        System.out.println("After object change: " + d.value); // 100
    }
}