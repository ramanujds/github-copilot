package com.rds.mytodoapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rds.mytodoapp.exception.ResourceNotFoundException;
import com.rds.mytodoapp.model.Task;
import com.rds.mytodoapp.repository.TaskRepository;

/**
 * Service layer for Task operations with basic validation and exceptions.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Create a new task.
     *
     * @param task Task payload; must not be null and must have a non-blank title
     * @return the created task with id assigned
     * @throws IllegalArgumentException if task is null or invalid
     */
    public Task createTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        validateTask(task);
        return taskRepository.save(task);
    }

    /**
     * Get a task by id.
     *
     * @param id task id; must not be null
     * @return found task
     * @throws IllegalArgumentException   if id is null
     * @throws ResourceNotFoundException if no task exists with the given id
     */
    public Task getTaskById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        return taskRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Task not found with id: " + id)
        );
    }

    /**
     * Update a task by id using provided payload.
     *
     * @param id          id to update; must not be null
     * @param updatedTask payload; must not be null and must be valid
     * @return updated task
     * @throws IllegalArgumentException   if id or updatedTask is invalid
     * @throws ResourceNotFoundException if task is not found
     */
    public Task updateTask(Long id, Task updatedTask) {
        if (id == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        if (updatedTask == null) {
            throw new IllegalArgumentException("Updated task must not be null");
        }
        validateTask(updatedTask);

        Task existing = taskRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Task not found with id: " + id)
        );

        // Apply allowed updates
        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setCompleted(updatedTask.isCompleted());
        existing.setDueDate(updatedTask.getDueDate());
        return taskRepository.save(existing);
    }

    /**
     * Delete a task by id.
     *
     * @param id id to delete; must not be null
     * @throws IllegalArgumentException   if id is null
     * @throws ResourceNotFoundException if task is not found
     */
    public void deleteTask(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
    }

    /**
     * Get all tasks.
     *
     * @return list of tasks (possibly empty)
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    private void validateTask(Task task) {
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Task title must not be blank");
        }
    }
}
