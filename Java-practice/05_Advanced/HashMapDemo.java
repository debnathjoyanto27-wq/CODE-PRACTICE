import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Integer> marks = new HashMap<>();
        marks.put("Rahim", 85);
        marks.put("Karim", 90);
        marks.put("Salma", 78);

        System.out.println("Marks: " + marks);
        System.out.println("Rahim's marks: " + marks.get("Rahim"));
        System.out.println("Has Karim? " + marks.containsKey("Karim"));
    }
}