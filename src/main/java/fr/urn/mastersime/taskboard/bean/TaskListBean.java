package fr.urn.mastersime.taskboard.bean;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;

@Named("taskList")
@RequestScoped
public class TaskListBean {
    @Inject
    private TaskRepository repository;

    public List<Task> getTodoTasks() {
        return repository.findByStatus(Task.Status.TODO);
    }
    public List<Task> getDoingTasks() {
        return repository.findByStatus(Task.Status.DOING);
    }
    public List<Task> getDoneTasks() {
        return repository.findByStatus(Task.Status.DONE);
    }
}