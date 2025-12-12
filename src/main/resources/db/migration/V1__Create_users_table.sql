CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       name VARCHAR(20),
                       email VARCHAR(35) UNIQUE
);