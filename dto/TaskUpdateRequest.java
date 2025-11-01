package com.rafaelnobre.sap.dto;

import com.rafaelnobre.sap.model.TaskStatus;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class TaskUpdateRequest {

    @Size(max = 120, message = "title deve ter no máximo 120 caracteres.")
    private String title;

    @Size(max = 2000, message = "description deve ter no máximo 2000 caracteres.")
    private String description;

    @Positive(message = "priority deve ser > 0.")
    private Integer priority;

    private String dueDate;         // ISO-8601 opcional
    private TaskStatus status;      // PENDING, IN_PROGRESS, DONE

    // getters e setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
