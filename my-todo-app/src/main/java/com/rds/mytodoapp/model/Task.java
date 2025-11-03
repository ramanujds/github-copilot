package com.rds.mytodoapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Task {


    // Create fields - id, title, description, status, dueDate as LocalDate
    // status should an enum with values: PENDING, IN_PROGRESS, COMPLETED
    public enum Status {
        PENDING, IN_PROGRESS, COMPLETED
    }
    @Id
    private Long id;
    @Column(nullable = false, length = 100)
    private String title;
    @Column(length = 500)
    private String description;
    @Column(nullable = false)
    private Status status;
    @Column
    private LocalDate dueDate;




}
