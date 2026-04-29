import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskService {
    public static class TaskSummary {
        private final int total;
        private final int completed;

        public TaskSummary(int total, int completed) {
            this.total = total;
            this.completed = completed;
        }

        public int getTotal() {
            return total;
        }

        public int getCompleted() {
            return completed;
        }

        public int getPending() {
            return total - completed;
        }
    }

    private final Map<String, List<TaskItem>> tasksByUser = new HashMap<>();
    private final Map<String, Integer> lastTaskIdByUser = new HashMap<>();

    public TaskItem addTask(String username, String title) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Please log in before adding tasks.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }

        String normalizedTitle = title.trim();
        List<TaskItem> tasks = tasksByUser.computeIfAbsent(username, key -> new ArrayList<>());
        int nextId = lastTaskIdByUser.getOrDefault(username, 0) + 1;
        lastTaskIdByUser.put(username, nextId);

        TaskItem item = new TaskItem(nextId, normalizedTitle);
        tasks.add(item);
        return item;
    }

    public boolean completeTask(String username, int taskId) {
        List<TaskItem> tasks = tasksByUser.get(username);
        if (tasks == null) {
            return false;
        }

        for (TaskItem item : tasks) {
            if (item.getId() == taskId) {
                if (!item.isCompleted()) {
                    item.markCompleted();
                }
                return true;
            }
        }

        return false;
    }

    public List<TaskItem> listTasks(String username) {
        List<TaskItem> tasks = tasksByUser.get(username);
        if (tasks == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(tasks);
    }

    public TaskSummary getSummary(String username) {
        List<TaskItem> tasks = tasksByUser.get(username);
        if (tasks == null || tasks.isEmpty()) {
            return new TaskSummary(0, 0);
        }

        int completed = 0;
        for (TaskItem item : tasks) {
            if (item.isCompleted()) {
                completed++;
            }
        }

        return new TaskSummary(tasks.size(), completed);
    }
}
