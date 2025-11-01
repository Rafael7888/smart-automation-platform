package com.rafaelnobre.sap.repository;

import com.rafaelnobre.sap.model.Task;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(Long id);
    List<Task> findAll();
    Task update(Long id, Task data);
    boolean delete(Long id);
    long count();
}
