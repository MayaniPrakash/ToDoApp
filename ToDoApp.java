import javax.swing.*;
import java.awt.*;

public class ToDoApp {

    public static void main(String[] args) {
        JFrame frame = new JFrame("To-Do List");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> taskList = new JList<>(model);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTextField taskField = new JTextField(15);
        JButton addBtn = new JButton("Add");
        JButton delBtn = new JButton("Delete");

        // Add task from text field on Add button click
        addBtn.addActionListener(e -> {
            String task = taskField.getText();
            if (!task.isEmpty()) {
                model.addElement(task);
                taskField.setText("");
            }
        });

        // Delete selected task on Delete button click
        delBtn.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                model.remove(selectedIndex);
            }
        });

        JPanel panel = new JPanel();
        panel.add(taskField);
        panel.add(addBtn);
        panel.add(delBtn);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(taskList), BorderLayout.CENTER);

        frame.setVisible(true);
    }
}