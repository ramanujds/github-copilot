-- Create the tasks table
CREATE TABLE tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    completed BOOLEAN DEFAULT FALSE
);

-- Insert some sample data
INSERT INTO tasks (title, description, completed) VALUES
('Task 1', 'Description for Task 1', FALSE),
('Task 2', 'Description for Task 2', TRUE),
('Task 3', 'Description for Task 3', FALSE);
INSERT INTO tasks (title, description, completed) VALUES
('Task 4', 'Description for Task 4', TRUE),
('Task 5', 'Description for Task 5', FALSE);
