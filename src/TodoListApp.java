import javax.swing.*;
import java.awt.*;
import java.io.*;

public class TodoListApp extends JFrame {

    private DefaultListModel<String> taskModel;
    private JList<String> taskList;
    private JTextField taskField;

    private static final String FILE_NAME = "tasks.txt";

    public TodoListApp() {
        setTitle("To-Do List");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);

        taskField = new JTextField();

        JButton addButton = new JButton("Add");
        JButton removeButton = new JButton("Remove");
        JButton completeButton = new JButton("Complete");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        // Top Panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 5));
        buttonPanel.add(removeButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(taskList), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button Actions
        addButton.addActionListener(e -> addTask());

        removeButton.addActionListener(e -> removeTask());

        completeButton.addActionListener(e -> completeTask());

        saveButton.addActionListener(e -> saveTasks());

        loadButton.addActionListener(e -> loadTasks());
    }

    private void addTask() {
        String task = taskField.getText().trim();

        if (!task.isEmpty()) {
            taskModel.addElement(task);
            taskField.setText("");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a task.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void removeTask() {
        int selectedIndex = taskList.getSelectedIndex();

        if (selectedIndex != -1) {
            taskModel.remove(selectedIndex);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Select a task to remove.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void completeTask() {
        int selectedIndex = taskList.getSelectedIndex();

        if (selectedIndex != -1) {
            String task = taskModel.get(selectedIndex);

            if (!task.startsWith("✓ ")) {
                taskModel.set(selectedIndex, "✓ " + task);
            }
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Select a task to complete.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void saveTasks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (int i = 0; i < taskModel.size(); i++) {
                writer.write(taskModel.get(i));
                writer.newLine();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Tasks saved successfully!"
            );

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving tasks: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void loadTasks() {
        taskModel.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {
                taskModel.addElement(line);
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Tasks loaded successfully!"
            );

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading tasks: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TodoListApp app = new TodoListApp();
            app.setVisible(true);
        });
    }
}