package com.rafaelnobre.sap.api;

import com.rafaelnobre.sap.model.Task;
import com.rafaelnobre.sap.model.TaskStatus;
import com.rafaelnobre.sap.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // Criar
    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody Task payload) {
        Task created = service.create(payload);
        return ResponseEntity.ok(created);
    }

    // Listar
    @GetMapping
    public ResponseEntity<List<Task>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    // Obter por ID (sem orElseThrow -> devolve 404 se não existir)
    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Atualizar (parcial)
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody Task data) {
        return service.update(id, data)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Alterar estado
    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long id, @RequestParam TaskStatus status) {
        return service.updateStatus(id, status)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Remover
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = service.delete(id);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
