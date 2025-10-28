package com.rds.mytodoapp.service;

import com.rds.mytodoapp.exception.ResourceNotFoundException;
import com.rds.mytodoapp.model.Task;
import com.rds.mytodoapp.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    private TaskRepository repository;
    private TaskService service;

    @BeforeEach
    void setUp() {
        repository = mock(TaskRepository.class);
        service = new TaskService(repository);
    }

    @Test
    void createTask_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.createTask(null));
    }

    @Test
    void createTask_blankTitle_throws() {
        Task t = new Task();
        t.setTitle("   ");
        assertThrows(IllegalArgumentException.class, () -> service.createTask(t));
    }

    @Test
    void createTask_success_saves() {
        Task t = new Task();
        t.setTitle("title");
        when(repository.save(any(Task.class))).thenAnswer(inv -> {
            Task s = inv.getArgument(0);
            s.setId(1L);
            return s;
        });
        Task created = service.createTask(t);
        assertEquals(1L, created.getId());
        verify(repository).save(t);
    }

    @Test
    void getTaskById_nullId_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.getTaskById(null));
    }

    @Test
    void getTaskById_found_returns() {
        Task t = new Task();
        t.setId(2L);
        when(repository.findById(2L)).thenReturn(Optional.of(t));
        Task found = service.getTaskById(2L);
        assertEquals(2L, found.getId());
    }

    @Test
    void getTaskById_notFound_throws() {
        when(repository.findById(3L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getTaskById(3L));
    }

    @Test
    void updateTask_nullId_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.updateTask(null, new Task()));
    }

    @Test
    void updateTask_nullPayload_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.updateTask(1L, null));
    }

    @Test
    void updateTask_validation_throws() {
        when(repository.findById(1L)).thenReturn(Optional.of(new Task()));
        Task upd = new Task();
        upd.setTitle(" ");
        assertThrows(IllegalArgumentException.class, () -> service.updateTask(1L, upd));
    }

    @Test
    void updateTask_notFound_throws() {
        when(repository.findById(10L)).thenReturn(Optional.empty());
        Task upd = new Task();
        upd.setTitle("valid");
        assertThrows(ResourceNotFoundException.class, () -> service.updateTask(10L, upd));
    }

    @Test
    void updateTask_success_updatesAndSaves() {
        Task existing = new Task();
        existing.setId(5L);
        existing.setTitle("old");
        when(repository.findById(5L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        Task upd = new Task();
        upd.setTitle("new");
        upd.setDescription("desc");
        upd.setCompleted(true);
        upd.setDueDate(LocalDate.now());

        Task updated = service.updateTask(5L, upd);
        assertEquals("new", updated.getTitle());
        assertTrue(updated.isCompleted());
        verify(repository).save(existing);
    }

    @Test
    void deleteTask_nullId_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask(null));
    }

    @Test
    void deleteTask_notFound_throws() {
        when(repository.existsById(8L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.deleteTask(8L));
    }

    @Test
    void deleteTask_success_deletes() {
        when(repository.existsById(9L)).thenReturn(true);
        service.deleteTask(9L);
        verify(repository).deleteById(9L);
    }

    @Test
    void getAllTasks_returnsList() {
        when(repository.findAll()).thenReturn(List.of(new Task(), new Task()));
        List<Task> list = service.getAllTasks();
        assertEquals(2, list.size());
        verify(repository).findAll();
    }
}
