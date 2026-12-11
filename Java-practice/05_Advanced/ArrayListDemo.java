import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Rahim");
        names.add("Karim");
        names.add("Salma");

        System.out.println("List: " + names);
        System.out.println("First element: " + names.get(0));
        names.remove("Karim");
        System.out.println("After removal: " + names);
    }
}