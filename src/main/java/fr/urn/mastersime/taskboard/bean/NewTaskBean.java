package fr.urn.mastersime.taskboard.bean;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("newTask")
@RequestScoped
public class NewTaskBean {

    @Inject
    private TaskRepository repository;

    private Task task = new Task();

    public NewTaskBean() {
        task.setStatus(Task.Status.TODO);
    }

    public Task getTask() {
        return task;
    }

    public String save() {
        repository.add(task);
        return "tasks?faces-redirect=true";
    }
}