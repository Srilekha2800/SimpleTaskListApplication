
package service;

import model.Task;
import repository.TaskRepository;
import exception.TaskNotFoundException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TaskService {

    private final List<Task> tasks;
    private final TaskRepository repository;

    private int nextId;

    public TaskService(TaskRepository repository) throws IOException {

        if (repository == null) {
            throw new IllegalArgumentException("Task repository cannot be null.");
        }

        this.repository = repository;

        // Load existing tasks once when the application starts.
        List<Task> loadedTasks = repository.loadTasks();
        if (loadedTasks == null) {
            throw new IOException("Task repository returned a null task list.");
        }
        this.tasks = new ArrayList<>(loadedTasks);

        Set<Integer> ids = new HashSet<>();
        for (Task task : tasks) {
            if (task == null) {
                throw new IOException("Task repository returned a null task.");
            }
            if (!ids.add(task.getId())) {
                throw new IOException(
                        "Task repository returned duplicate ID " + task.getId());
            }
        }

        // Generate the next unique ID.
        this.nextId = 1;

        for (Task task : tasks) {
            if (task.getId() >= nextId) {
                nextId = task.getId() == Integer.MAX_VALUE
                        ? Integer.MAX_VALUE
                        : task.getId() + 1;
            }
        }
    }

    // Add a new task.
    public void addTask(String title) throws IOException {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Task title cannot be empty.");
        }
        if (tasks.stream().anyMatch(task -> task.getId() == nextId)) {
            throw new IOException("Task ID limit has been reached.");
        }

        Task task = new Task(nextId, title.trim(), false);

        tasks.add(task);

        try {
            repository.saveTasks(tasks);
            if (nextId < Integer.MAX_VALUE) {
                nextId++;
            }
        } catch (IOException e) {
            tasks.remove(task);
            throw e;
        }
    }

    // Return all tasks.
    public List<Task> getAllTasks() {

        List<Task> copy = new ArrayList<>(tasks.size());
        for (Task task : tasks) {
            copy.add(new Task(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted()));
        }
        return List.copyOf(copy);
    }

    // Remove a task using its ID.
    public void removeTask(int id)
            throws TaskNotFoundException, IOException {

        Task task = findTaskById(id);
        int index = tasks.indexOf(task);
        tasks.remove(index);

        try {
            repository.saveTasks(tasks);
        } catch (IOException e) {
            tasks.add(index, task);
            throw e;
        }
    }

    // Mark a task as completed.
    public void markTaskCompleted(int id)
            throws TaskNotFoundException, IOException {

        Task task = findTaskById(id);

        if (task.isCompleted()) {
            return;
        }

        task.markCompleted();

        try {
            repository.saveTasks(tasks);
        } catch (IOException e) {
            task.setCompleted(false);
            throw e;
        }
    }

    // Find a task using its ID.
    private Task findTaskById(int id)
            throws TaskNotFoundException {

        for (Task task : tasks) {

            if (task.getId() == id) {
                return task;
            }
        }

        throw new TaskNotFoundException(
                "Task with ID " + id + " was not found.");
    }
}
