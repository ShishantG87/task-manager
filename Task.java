public class Task {

    // ─── ATTRIBUTES ─────────────────────────────────────────────────────────────
    private String taskId;
    private String taskName;
    private String dueDate;
    private String taskType;
    private String description;
    private Boolean completed;

    // ─── CONSTRUCTOR ────────────────────────────────────────────────────────────
    public Task(String taskId, String taskName,
                String dueDate, String taskType,
                String description, Boolean completed) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.taskType = taskType;
        this.description = description;
        this.completed = completed;
    }

    // ─── GETTERS ────────────────────────────────────────────────────────────────
    public String getId() {
        return this.taskId;
    }
    public String getName() {
        return this.taskName;
    }
    public String getDate() {
        return this.dueDate;
    }
    public String getType() {
        return this.taskType;
    }
    public String getDescription() {
        return this.description;
    }
    public Boolean isDone() {
        return this.completed;
    }

    // ─── SETTERS ────────────────────────────────────────────────────────────────
    public void setId(String taskId) {
        this.taskId = taskId;
    }
    public void setName(String taskName) {
        this.taskName = taskName;
    }
    public void setDate(String dueDate) {
        this.dueDate = dueDate;
    }
    public void setType(String taskType) {
        this.taskType = taskType;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setDone(boolean completed) {
        this.completed = completed;
    }
    // ─── DISPLAY METHOD ─────────────────────────────────────────────────────────
    public void displayInfo() {
        System.out.println("\tTask ID: " + this.taskId);
        System.out.println("\tName of task: " + this.taskName);
        System.out.println("\tDue Date: " + this.dueDate);
        System.out.println("\tType of task: " + this.taskType);
        System.out.println("\tDescription: " + this.description);
        if (this.completed) {
            System.out.println("\tTask is completed");
        } else {
            System.out.println("\tTask is not completed");
        }
    }
}
