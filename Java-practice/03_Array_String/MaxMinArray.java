public class MaxMinArray {
    public static void main(String[] args) {
        int[] arr = { 15, 8, 25, 3, 42, 10 };
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
            if (arr[i] < min)
                min = arr[i];
        }
        System.out.println("Max: " + max + ", Min: " + min);
    }
}