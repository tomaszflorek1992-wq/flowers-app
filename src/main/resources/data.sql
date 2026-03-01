-- CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(50));
-- CREATE TABLE flowers (id INT PRIMARY KEY, flower_name VARCHAR(50), user_id INT REFERENCES users(id));
-- INSERT INTO users (id, name) VALUES (1, 'Tomek');
-- INSERT INTO flowers (id, flower_name, user_id) VALUES (101, 'Roza', 1), (102, 'Tulipan', 1), (103, 'Kaktus', 1), (104, 'Fikus', 1), (105, 'Bratek', 1);

DROP TABLE IF EXISTS flowers;
DROP TABLE IF EXISTS users;
CREATE TABLE users (
                       id INT NOT NULL AUTO_INCREMENT,
                       name VARCHAR(255) NOT NULL,
                       PRIMARY KEY (id)
);

CREATE TABLE flowers (
                         id INT NOT NULL AUTO_INCREMENT,
                         flower_name VARCHAR(255) NOT NULL,
                         user_id INT,
                         PRIMARY KEY (id)
);
INSERT INTO flowers (flower_name) VALUES ('Narcyz'), ('Roza'), ('Hiacynt'), ('Przebisnieg'), ('Tulipan');