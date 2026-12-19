
package repository;

import model.Task;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FileTaskRepository implements TaskRepository {

    private final Path filePath;

    public FileTaskRepository() {
        this(Path.of("data", "tasks.txt"));
    }

    public FileTaskRepository(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("Task file path cannot be null.");
        }
        this.filePath = filePath;
    }

    @Override
    public List<Task> loadTasks() throws IOException {

        List<Task> tasks = new ArrayList<>();

        // If the file does not exist, return an empty list.
        if (!Files.exists(filePath)) {
            return tasks;
        }

        List<String> lines = Files.readAllLines(
                filePath, StandardCharsets.UTF_8);

        int lineNumber = 0;
        Set<Integer> ids = new HashSet<>();

        for (String line : lines) {

            lineNumber++;

            if (line.isBlank()) {
                continue;
            }

            try {
                String[] parts = line.split("\\|", 3);

                if (parts.length != 3) {
                    throw new IllegalArgumentException("Invalid format");
                }

                int id = Integer.parseInt(parts[0]);
                if (id < 1) {
                    throw new IllegalArgumentException("Invalid task ID");
                }
                if (!ids.add(id)) {
                    throw new IllegalArgumentException("Duplicate task ID");
                }

                if (!parts[1].equals("true")
                        && !parts[1].equals("false")) {
                    throw new IllegalArgumentException("Invalid status");
                }

                boolean completed = Boolean.parseBoolean(parts[1]);

                String title = new String(
                        Base64.getDecoder().decode(parts[2]),
                        StandardCharsets.UTF_8);

                tasks.add(new Task(id, title, completed));

            } catch (IllegalArgumentException e) {

                throw new IOException(
                        "Invalid task data at line " + lineNumber, e);
            }
        }

        return tasks;
    }

    @Override
    public void saveTasks(List<Task> tasks) throws IOException {

        if (tasks == null) {
            throw new IllegalArgumentException("Tasks cannot be null.");
        }

        Path parent = filePath.getParent();
        if (parent == null) {
            throw new IOException("Task file has no parent directory.");
        }

        // Create the data directory if it does not exist.
        Files.createDirectories(parent);

        List<String> lines = new ArrayList<>();
        Set<Integer> ids = new HashSet<>();

        for (Task task : tasks) {

            if (task == null) {
                throw new IllegalArgumentException("Task cannot be null.");
            }
            if (!ids.add(task.getId())) {
                throw new IllegalArgumentException(
                        "Duplicate task ID: " + task.getId());
            }

            String encodedTitle = Base64.getEncoder().encodeToString(
                    task.getTitle().getBytes(StandardCharsets.UTF_8));

            String line = task.getId() + "|" +
                          task.isCompleted() + "|" +
                          encodedTitle;

            lines.add(line);
        }

        Path temporaryFile = Files.createTempFile(
                parent, "tasks-", ".tmp");

        try {
            Files.write(
                    temporaryFile,
                    lines,
                    StandardCharsets.UTF_8
            );
            Files.move(
                    temporaryFile,
                    filePath,
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING
            );
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }
}
