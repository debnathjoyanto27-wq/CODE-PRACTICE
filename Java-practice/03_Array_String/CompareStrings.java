public class CompareStrings {
    public static void main(String[] args) {
        String s1 = "Apple";
        String s2 = "Apple";

        if (s1.equals(s2)) {
            System.out.println("Strings are equal using .equals()");
        } else {
            System.out.println("Strings are not equal");
        }

        // .equals() vs == এর পার্থক্য বোঝার জন্য
        String s3 = new String("Apple");
        if (s1 == s3) {
            System.out.println("s1 == s3");
        } else {
            System.out.println("s1 != s3 (because == checks memory reference)");
        }
    }
}