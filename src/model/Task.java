
package model;

public class Task {

    private final int id;
    private String title;
    private boolean completed;

    public Task(int id, String title, boolean completed) {
        if (id < 1) {
            throw new IllegalArgumentException("Task ID must be positive.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }

        this.id = id;
        this.title = title.trim();
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void markCompleted() {
        this.completed = true;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        String status = completed ? "COMPLETED" : "PENDING";

        return "ID: " + id +
               " | Title: " + title +
               " | Status: " + status;
    }
}
