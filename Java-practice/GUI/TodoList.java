import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TodoList extends JFrame {
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField inputField;

    public TodoList() {
        setTitle("To-Do List");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 18));
        JScrollPane scrollPane = new JScrollPane(taskList);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout(5, 5));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 18));
        bottomPanel.add(inputField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3, 5, 5));

        JButton addBtn = new JButton("Add");
        JButton removeBtn = new JButton("Remove");
        JButton doneBtn = new JButton("Done");

        addBtn.addActionListener(e -> {
            String task = inputField.getText().trim();
            if (!task.isEmpty()) {
                listModel.addElement(task);
                inputField.setText("");
            }
        });

        removeBtn.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1)
                listModel.remove(index);
        });

        doneBtn.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                String task = listModel.get(index);
                listModel.set(index, "✔ " + task);
            }
        });

        buttonPanel.add(addBtn);
        buttonPanel.add(removeBtn);
        buttonPanel.add(doneBtn);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodoList());
    }
}