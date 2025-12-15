DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id INT PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       firstName VARCHAR(50),
                       lastName VARCHAR(50),
                       active BOOLEAN DEFAULT TRUE
);

INSERT INTO users (username, email, password, firstName, lastName, active)
VALUES
    ('john_doe', 'john@example.com', 'password123', 'John', 'Doe', TRUE),
    ('jane_smith', 'jane@example.com', 'password456', 'Jane', 'Smith', TRUE),
    ('bob_martin', 'bob@example.com', 'password789', 'Bob', 'Martin', TRUE),
    ('alice_dupont', 'alice@example.com', 'passwordabc', 'Alice', 'Dupont', TRUE),
    ('charlie_brown', 'charlie@example.com', 'passwordxyz', 'Charlie', 'Brown', FALSE);