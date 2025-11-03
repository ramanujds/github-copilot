package com.rds.mytodoapp.api;

import com.rds.mytodoapp.model.Task;
import com.rds.mytodoapp.respository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing tasks.
 * Provides endpoints for create, read (single/all), update, delete,
 * and simple queries by status and due date.
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Create a new task.
     *
     * @param task request body with task data
     * @return 201 Created with Location header and created task in body
     */
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task saved = taskRepository.save(task);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    /**
     * Get all tasks.
     *
     * @return 200 OK with list of tasks
     */
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get a task by id.
     *
     * @param id task id
     * @return 200 OK with task or 404 Not Found if missing
     */
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        Optional<Task> opt = taskRepository.findById(id);
        return opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Update an existing task.
     *
     * @param id   id of the task to update
     * @param body task fields to replace (id in body is ignored)
     * @return 200 OK with updated task or 404 Not Found if missing
     */
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task body) {
        Optional<Task> opt = taskRepository.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Task existing = opt.get();
        existing.setTitle(body.getTitle());
        existing.setDescription(body.getDescription());
        existing.setStatus(body.getStatus());
        existing.setDueDate(body.getDueDate());
        Task saved = taskRepository.save(existing);
        return ResponseEntity.ok(saved);
    }

    /**
     * Delete a task.
     *
     * @param id id of the task to delete
     * @return 204 No Content if deleted or 404 Not Found if missing
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        taskRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get tasks by status.
     *
     * @param statusOneOf PENDING, IN_PROGRESS, COMPLETED (case-sensitive)
     * @return 200 OK with matching tasks or 400 Bad Request for invalid enum
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getByStatus(@PathVariable("status") String statusOneOf) {
        try {
            Task.Status status = Task.Status.valueOf(statusOneOf);
            List<Task> tasks = taskRepository.findByStatus(status);
            return ResponseEntity.ok(tasks);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("Invalid status. Allowed: PENDING, IN_PROGRESS, COMPLETED");
        }
    }

    /**
     * Get tasks with dueDate before the provided date.
     *
     * @param dueDate date in ISO format yyyy-MM-dd
     * @return 200 OK with matching tasks or 400 Bad Request for invalid date format
     */
    @GetMapping("/due-before")
    public ResponseEntity<?> getByDueDateBefore(@RequestParam("date") String dueDate) {
        try {
            LocalDate date = LocalDate.parse(dueDate);
            List<Task> tasks = taskRepository.findByDueDateBefore(date);
            return ResponseEntity.ok(tasks);
        } catch (DateTimeParseException ex) {
            return ResponseEntity.badRequest().body("Invalid date format. Use yyyy-MM-dd");
        }
    }
}