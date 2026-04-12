import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import java.util.function.Supplier;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class TaskPanel extends JPanel {
    private final TaskService taskService;
    private final Supplier<String> currentUserSupplier;
    private final JTextField taskTitleField;
    private final JTextField completeIdField;
    private final JTextArea taskListArea;
    private final JLabel status;
    private final JLabel summary;

    public TaskPanel(TaskService taskService, Supplier<String> currentUserSupplier) {
        this.taskService = taskService;
        this.currentUserSupplier = currentUserSupplier;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JLabel title = new JLabel("Task Manager");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(4, 0, 8, 0));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(4, 0, 4, 8);
        form.add(new JLabel("Task title:"), gbc);

        taskTitleField = new JTextField();
        taskTitleField.setColumns(20);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        form.add(taskTitleField, gbc);

        JButton addButton = new JButton("Add Task");
        gbc.gridx = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        gbc.insets = new Insets(4, 8, 4, 0);
        form.add(addButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(4, 0, 4, 8);
        form.add(new JLabel("Complete task ID:"), gbc);

        completeIdField = new JTextField();
        completeIdField.setColumns(8);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        form.add(completeIdField, gbc);

        JButton completeButton = new JButton("Mark Complete");
        gbc.gridx = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        gbc.insets = new Insets(4, 8, 4, 0);
        form.add(completeButton, gbc);

        taskListArea = new JTextArea();
        taskListArea.setEditable(false);
        taskListArea.setFocusable(false);
        taskListArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane listScrollPane = new JScrollPane(taskListArea);

        status = new JLabel("Log in to manage your tasks.");
        status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        status.setForeground(new Color(90, 90, 90));

        summary = new JLabel("Total: 0 | Completed: 0 | Pending: 0");
        summary.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        summary.setForeground(new Color(90, 90, 90));
        summary.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(event -> refreshView());

        addButton.addActionListener(event -> onAddTask());
        completeButton.addActionListener(event -> onCompleteTask());

        JPanel center = new JPanel(new BorderLayout());
        center.add(form, BorderLayout.NORTH);
        center.add(listScrollPane, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.add(status, BorderLayout.NORTH);
        footer.add(summary, BorderLayout.CENTER);
        footer.add(refreshButton, BorderLayout.EAST);

        add(center, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        refreshView();
    }

    public void refreshView() {
        String currentUser = currentUserSupplier.get();
        if (currentUser == null) {
            taskListArea.setText("Please login to view your task list.");
            summary.setText("Total: 0 | Completed: 0 | Pending: 0");
            status.setText("You are not logged in.");
            status.setForeground(new Color(160, 70, 20));
            return;
        }

        List<TaskItem> tasks = taskService.listTasks(currentUser);
        StringBuilder builder = new StringBuilder();
        if (tasks.isEmpty()) {
            builder.append("No tasks yet. Add your first task.");
        } else {
            for (TaskItem item : tasks) {
                String marker = item.isCompleted() ? "[x]" : "[ ]";
                builder.append(String.format("%s #%d - %s%n", marker, item.getId(), item.getTitle()));
            }
        }

        taskListArea.setText(builder.toString());
        TaskService.TaskSummary taskSummary = taskService.getSummary(currentUser);
        summary.setText(
                "Total: " + taskSummary.getTotal() +
                " | Completed: " + taskSummary.getCompleted() +
                " | Pending: " + taskSummary.getPending()
        );
        status.setText("Task list loaded for user: " + currentUser);
        status.setForeground(new Color(25, 85, 15));
    }

    private void onAddTask() {
        String currentUser = currentUserSupplier.get();
        String title = taskTitleField.getText();
        try {
            TaskItem item = taskService.addTask(currentUser, title);
            taskTitleField.setText("");
            status.setText("Added task #" + item.getId() + ".");
            status.setForeground(new Color(25, 85, 15));
            refreshView();
            taskTitleField.requestFocusInWindow();
        } catch (IllegalArgumentException ex) {
            status.setText(ex.getMessage());
            status.setForeground(new Color(160, 70, 20));
        }
    }

    private void onCompleteTask() {
        String currentUser = currentUserSupplier.get();
        if (currentUser == null) {
            status.setText("Please log in first.");
            status.setForeground(new Color(160, 70, 20));
            return;
        }

        String idText = completeIdField.getText().trim();
        if (idText.isEmpty()) {
            status.setText("Enter task ID to mark complete.");
            status.setForeground(new Color(160, 70, 20));
            return;
        }

        int taskId;
        try {
            taskId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            status.setText("Task ID must be a number.");
            status.setForeground(new Color(160, 70, 20));
            return;
        }

        boolean updated = taskService.completeTask(currentUser, taskId);
        if (updated) {
            status.setText("Task #" + taskId + " marked complete.");
            status.setForeground(new Color(25, 85, 15));
            completeIdField.setText("");
            refreshView();
        } else {
            status.setText("Task not found for this user.");
            status.setForeground(new Color(160, 70, 20));
        }
    }
}
