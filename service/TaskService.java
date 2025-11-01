package com.rafaelnobre.sap.service;

import com.rafaelnobre.sap.model.Task;
import com.rafaelnobre.sap.model.TaskStatus;
import com.rafaelnobre.sap.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Task create(Task task) {
        if (task.getCreatedAt() == null) task.setCreatedAt(LocalDateTime.now());
        if (task.getUpdatedAt() == null) task.setUpdatedAt(LocalDateTime.now());
        if (task.getStatus() == null) task.setStatus(TaskStatus.PENDING);
        return repo.save(task);
    }

    // LIST
    public List<Task> listAll() {
        return repo.findAll();
    }

    // GET ONE
    public Optional<Task> getById(Long id) {
        return repo.findById(id);
    }

    // UPDATE (merge: só aplica campos não-nulos)
    public Optional<Task> update(Long id, Task data) {
        Optional<Task> opt = repo.findById(id);
        if (opt.isEmpty()) return Optional.empty();

        Task t = opt.get();
        if (data.getTitle() != null) t.setTitle(data.getTitle());
        if (data.getDescription() != null) t.setDescription(data.getDescription());
        if (data.getPriority() != null) t.setPriority(data.getPriority());
        if (data.getDueDate() != null) t.setDueDate(data.getDueDate());
        if (data.getStatus() != null) t.setStatus(data.getStatus());

        t.setUpdatedAt(LocalDateTime.now());
        return Optional.of(repo.update(id, t));
    }

    // UPDATE STATUS
    public Optional<Task> updateStatus(Long id, TaskStatus status) {
        Optional<Task> opt = repo.findById(id);
        if (opt.isEmpty()) return Optional.empty();

        Task t = opt.get();
        t.setStatus(status);
        t.setUpdatedAt(LocalDateTime.now());
        return Optional.of(repo.update(id, t));
    }

    // DELETE
    public boolean delete(Long id) {
        return repo.delete(id);
    }

    public long count() {
        return repo.count();
    }
}


