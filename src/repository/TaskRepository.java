
package repository;

import model.Task;
import java.io.IOException;
import java.util.List;

public interface TaskRepository {

    List<Task> loadTasks() throws IOException;

    void saveTasks(List<Task> tasks) throws IOException;
}
