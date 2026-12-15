package fr.urn.mastersime.taskboard.bean;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.TaskRepository;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("detailedTask")
@ViewScoped
public class DetailTaskBean implements Serializable {

    @Inject
    private TaskRepository repository;

    private Integer id;
    private String name;
    private String description;
    private Task.Status status;
    private boolean exists;

    public void onload() {
        if (id == null) {
            return;
        }

        Task task = repository.findById(id);
        if (task != null) {
            exists = true;
            name = task.getName();
            description = task.getDescription();
            status = task.getStatus();
        }
    }
    public String save() {
        if (exists) {
            Task task = new Task();
            task.setId(id);
            task.setName(name);
            task.setDescription(description);
            task.setStatus(status);
            repository.update(task);
        }
        return "tasks?faces-redirect=true";
    }
    public String delete() {
        if (exists) {
            repository.delete(id);
        }
        return "tasks?faces-redirect=true";
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Task.Status getStatus() {
        return status;
    }
    public void setStatus(Task.Status status) {
        this.status = status;
    }
    public boolean isExists() {
        return exists;
    }
}