import javax.swing.*;

public class GuessingGame {
    public static void main(String[] args) {
        int randomNum = (int) (Math.random() * 100) + 1;
        int attempts = 0;
        boolean correct = false;
        
        JOptionPane.showMessageDialog(null, "১ থেকে ১০০ এর মধ্যে একটি সংখ্যা ভেবেছি। অনুমান করুন!");
        
        while (!correct) {
            String input = JOptionPane.showInputDialog("আপনার অনুমান লিখুন:");
            if (input == null) break; // ক্যান্সেল করলে বন্ধ হবে
            try {
                int guess = Integer.parseInt(input);
                attempts++;
                
                if (guess < randomNum) {
                    JOptionPane.showMessageDialog(null, "বড় সংখ্যা দিন!");
                } else if (guess > randomNum) {
                    JOptionPane.showMessageDialog(null, "ছোট সংখ্যা দিন!");
                } else {
                    JOptionPane.showMessageDialog(null, "সঠিক! আপনি " + attempts + " বার চেষ্টা করেছেন।");
                    correct = true;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "শুধু সংখ্যা লিখুন!");
            }
        }
    }
}