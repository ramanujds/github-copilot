-- consider the following java fields and generate the sql schema and insert some sample data


--     class Task
--     private Long id;
--     private String title;
--     private String description;
--     private LocalDate dueDate;
--     private boolean isCompleted;

CREATE TABLE task
(
    id           BIGINT  NOT NULL,
    title        VARCHAR(255),
    description  VARCHAR(255),
    due_date     date,
    is_completed BOOLEAN NOT NULL,
    CONSTRAINT pk_task PRIMARY KEY (id)
);

INSERT INTO Task (id, title, description, due_date, is_completed) VALUES
(1, 'Buy groceries', 'Milk, Bread, Eggs, Butter', '2024-07-01', FALSE),
(2, 'Finish project report', 'Complete the final draft of the project report', '2024-07-05', FALSE),
(3, 'Call mom', 'Check in with mom and see how she is doing', '2024-06-30', TRUE),
(4, 'Workout', 'Go for a 30-minute run and do strength training', '2024-07-02', FALSE),
(5, 'Read a book', 'Finish reading "The Great Gatsby"', '2024-07-10', FALSE);

