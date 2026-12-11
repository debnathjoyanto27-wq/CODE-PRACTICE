import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class IdeaVault extends JFrame {
    private JTextArea ideaArea;
    private JList<String> savedIdeasList;
    private DefaultListModel<String> listModel;

    public IdeaVault() {
        setTitle("🧠 My Idea Vault - Unique Project");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // রঙের থিম (আলাদা দেখতে)
        Color bgColor = new Color(40, 44, 52);
        Color fgColor = new Color(220, 220, 220);
        Color buttonColor = new Color(97, 175, 239);

        // বাম দিকের প্যানেল (নতুন আইডিয়া লেখার জন্য)
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBackground(bgColor);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Write a new idea:");
        titleLabel.setForeground(fgColor);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        inputPanel.add(titleLabel, BorderLayout.NORTH);

        ideaArea = new JTextArea();
        ideaArea.setLineWrap(true);
        ideaArea.setWrapStyleWord(true);
        ideaArea.setBackground(new Color(50, 54, 62));
        ideaArea.setForeground(fgColor);
        ideaArea.setCaretColor(fgColor);
        ideaArea.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(new JScrollPane(ideaArea), BorderLayout.CENTER);

        JButton saveBtn = new JButton("💾 Save Idea");
        saveBtn.setBackground(buttonColor);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        inputPanel.add(saveBtn, BorderLayout.SOUTH);

        // ডান দিকের প্যানেল (সেভ করা আইডিয়ার লিস্ট)
        JPanel listPanel = new JPanel(new BorderLayout(5, 5));
        listPanel.setBackground(bgColor);
        listPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel historyLabel = new JLabel("Saved Ideas History:");
        historyLabel.setForeground(fgColor);
        historyLabel.setFont(new Font("Arial", Font.BOLD, 16));
        listPanel.add(historyLabel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        savedIdeasList = new JList<>(listModel);
        savedIdeasList.setBackground(new Color(50, 54, 62));
        savedIdeasList.setForeground(fgColor);
        savedIdeasList.setFont(new Font("Arial", Font.PLAIN, 12));
        listPanel.add(new JScrollPane(savedIdeasList), BorderLayout.CENTER);

        // ডিলিট বাটন
        JButton deleteBtn = new JButton("🗑 Delete Selected");
        deleteBtn.setBackground(new Color(224, 108, 117));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        listPanel.add(deleteBtn, BorderLayout.SOUTH);

        // স্প্লিট প্যান (বাম এবং ডান দিক আলাদা করতে)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, inputPanel, listPanel);
        splitPane.setDividerLocation(350);
        splitPane.setBackground(bgColor);
        add(splitPane, BorderLayout.CENTER);

        // গ্লোবাল সেটিংস
        getContentPane().setBackground(bgColor);

        // সেভ বাটনের অ্যাকশন
        saveBtn.addActionListener(e -> {
            String idea = ideaArea.getText().trim();
            if (!idea.isEmpty()) {
                String timestamp = new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date());
                String formattedIdea = "[" + timestamp + "] " + idea;
                listModel.addElement(formattedIdea);
                ideaArea.setText("");
                saveToFile(); // ফাইলে সেভ করবে
            } else {
                JOptionPane.showMessageDialog(this, "Please write something first!");
            }
        });

        // ডিলিট বাটনের অ্যাকশন
        deleteBtn.addActionListener(e -> {
            int selectedIndex = savedIdeasList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
                saveToFile(); // ফাইলে সেভ করবে
            }
        });

        // অ্যাপ চালু হলে আগের সেভ করা আইডিয়া লোড করবে
        loadFromFile();

        setVisible(true);
    }

    // ফাইলে আইডিয়া সেভ করার মেথড
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("idea_vault.txt"))) {
            for (int i = 0; i < listModel.size(); i++) {
                writer.write(listModel.get(i));
                writer.newLine();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    // ফাইল থেকে আইডিয়া লোড করার মেথড
    private void loadFromFile() {
        File file = new File("idea_vault.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    listModel.addElement(line);
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IdeaVault());
    }
}