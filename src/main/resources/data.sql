DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       firstName VARCHAR(50),
                       lastName VARCHAR(50),
                       active BOOLEAN DEFAULT TRUE
);

INSERT INTO users ( email, password, firstName, lastName, active)
VALUES
    ( 'john@example.com', 'password123', 'John', 'Doe', TRUE),
    ( 'jane@example.com', 'password456', 'Jane', 'Smith', TRUE),
    ('bob@example.com', 'password789', 'Bob', 'Martin', TRUE),
    ( 'alice@example.com', 'passwordabc', 'Alice', 'Dupont', TRUE),
    ( 'charlie@example.com', 'passwordxyz', 'Charlie', 'Brown', FALSE);