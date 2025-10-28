package com.rds.mytodoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rds.mytodoapp.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
