package com.rds.mytodoapp.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rds.mytodoapp.exception.ResourceNotFoundException;
import com.rds.mytodoapp.model.Task;
import com.rds.mytodoapp.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class TaskControllerTest {

    private MockMvc mvc;
    private TaskService taskService;
    private ObjectMapper mapper;
    private Task sample;

    @BeforeEach
    void setUp() {
        taskService = Mockito.mock(TaskService.class);
        TaskController controller = new TaskController(taskService);
        mvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        mapper = new ObjectMapper();

        sample = new Task();
        sample.setId(1L);
        sample.setTitle("hello");
        sample.setDescription("desc");
        sample.setDueDate(LocalDate.now());
        sample.setCompleted(false);
    }

    @Test
    void createTask_returnsCreated() throws Exception {
        Task input = new Task();
        input.setTitle("hello");
        Task created = new Task();
        created.setId(1L);
        created.setTitle("hello");

        when(taskService.createTask(Mockito.any(Task.class))).thenReturn(created);

        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/tasks/1")))
                .andExpect(jsonPath("$.id").value(1));

        verify(taskService).createTask(Mockito.any(Task.class));
    }

    @Test
    void createTask_badRequest_onServiceValidation() throws Exception {
        Task input = new Task();
        input.setTitle(" ");
        when(taskService.createTask(Mockito.any(Task.class)))
                .thenThrow(new IllegalArgumentException("Task title must not be blank"));

        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(input)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllTasks_returnsOk() throws Exception {
        when(taskService.getAllTasks()).thenReturn(List.of(sample));
        mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
        verify(taskService).getAllTasks();
    }

    @Test
    void getTaskById_found_returnsOk() throws Exception {
        when(taskService.getTaskById(1L)).thenReturn(sample);
        mvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
        verify(taskService).getTaskById(1L);
    }

    @Test
    void getTaskById_notFound_returnsNotFound() throws Exception {
        when(taskService.getTaskById(2L)).thenThrow(new ResourceNotFoundException("not found"));
        mvc.perform(get("/api/tasks/2"))
                .andExpect(status().isNotFound());
        verify(taskService).getTaskById(2L);
    }

    @Test
    void updateTask_ok() throws Exception {
        Task update = new Task();
        update.setTitle("updated");
        Task saved = new Task();
        saved.setId(1L);
        saved.setTitle("updated");

        when(taskService.updateTask(eq(1L), Mockito.any(Task.class))).thenReturn(saved);

        mvc.perform(put("/api/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("updated"));

        verify(taskService).updateTask(eq(1L), Mockito.any(Task.class));
    }

    @Test
    void updateTask_notFound() throws Exception {
        when(taskService.updateTask(eq(99L), Mockito.any(Task.class)))
                .thenThrow(new ResourceNotFoundException("not found"));
        mvc.perform(put("/api/tasks/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(new Task())))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteTask_noContent() throws Exception {
        doNothing().when(taskService).deleteTask(1L);
        mvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isNoContent());
        verify(taskService).deleteTask(1L);
    }

    @Test
    void deleteTask_notFound() throws Exception {
        doThrow(new ResourceNotFoundException("not found")).when(taskService).deleteTask(5L);
        mvc.perform(delete("/api/tasks/5"))
                .andExpect(status().isNotFound());
    }
}
