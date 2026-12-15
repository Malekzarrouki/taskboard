package fr.urn.mastersime.taskboard.model;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class TaskRepository {

    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void add(Task task) {
        task.setId(nextId);
        nextId++;
        tasks.add(task);
    }

    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public List<Task> findByStatus(Task.Status status) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }

    public void update(Task modifiedTask) {
        Task task = findById(modifiedTask.getId());
        if (task != null) {
            task.setName(modifiedTask.getName());
            task.setDescription(modifiedTask.getDescription());
            task.setStatus(modifiedTask.getStatus());
        }
    }

    public void delete(int id) {
        Task task = findById(id);
        if (task != null) {
            tasks.remove(task);
        }
    }
}