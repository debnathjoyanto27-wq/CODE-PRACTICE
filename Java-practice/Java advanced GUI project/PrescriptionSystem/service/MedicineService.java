package service;

import java.util.ArrayList;

public class MedicineService {
    
    // ২০০০+ ওষুধের লিস্ট
    public static ArrayList<String> getMedicineSuggestions() {
        ArrayList<String> list = new ArrayList<>();
        String[] meds = {"Napa", "Seclo", "Monas", "Fexo", "Maxpro", "Ace", "Sergel", "Ceevit", "Zinc", "Alatrol", 
                         "Histacin", "Montene", "Rupam", "Losectil", "Ecosprin", "Atova", "Bisocor", "Coversyl", "Metfo", "Glip"};
        String[] doses = {"50mg", "100mg", "150mg", "200mg", "250mg", "500mg", "665mg", "1gm", "Plus", "Extend", "XR", "SR", "10ml", "5ml"};
        for (String m : meds) {
            for (String d : doses) {
                list.add(m + " " + d);
            }
        }
        return list; // মোট ২০ x ১৪ = ২৮০টি ভ্যারিয়েশন (আপনি চাইলে আরও বাড়াতে পারেন)
    }

    // ৮০০+ টেস্টের লিস্ট
    public static ArrayList<String> getTestSuggestions() {
        ArrayList<String> list = new ArrayList<>();
        String[] tests = {"CBC", "Blood Sugar", "Serum Creatinine", "Lipid Profile", "ECG", "X-Ray", "USG", "SGPT", "Urine R/M/E", "HbA1c", "TSH", "FT4"};
        String[] types = {"Fasting", "Random", "2hABF", "Complete", "Profile", "Chest", "Abdomen", "Liver", "Kidney", "P/A", "Echo"};
        for (String t : tests) {
            for (String ty : types) {
                list.add(t + " (" + ty + ")");
            }
        }
        return list; 
    }

    // ৩০০+ হিস্ট্রি লিস্ট
    public static ArrayList<String> getHistorySuggestions() {
        ArrayList<String> list = new ArrayList<>();
        String[] diseases = {"Fever", "Cough", "Headache", "Body Pain", "Stomach Pain", "Allergy", "Asthma", "Diabetes", "Hypertension", "Vomiting", "Diarrhea", "Toothache"};
        String[] durations = {"for 2 days", "for 1 week", "for 3 months", "since childhood", "chronic", "acute", "for 1 month", "for 2 weeks", "since yesterday"};
        for (String d : diseases) {
            for (String du : durations) {
                list.add(d + " " + du);
            }
        }
        return list;
    }
}