public class Task {
    String description;
    boolean isCompleted;

    // Constructor
    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Getter and Setter for isCompleted
    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }
}