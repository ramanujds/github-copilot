package com.rds.mytodoapp.respository;

import com.rds.mytodoapp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long>{

    // get task by status
    @Query("FROM Task t WHERE t.status = :status")
    List<Task> findByStatus(Task.Status status);

    // get task by due date before a specific date
    @Query("FROM Task t WHERE t.dueDate < :dueDate")
    List<Task> findByDueDateBefore(java.time.LocalDate dueDate);


}
