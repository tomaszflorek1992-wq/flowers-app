-- CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(50));
-- CREATE TABLE flowers (id INT PRIMARY KEY, flower_name VARCHAR(50), user_id INT REFERENCES users(id));
-- INSERT INTO users (id, name) VALUES (1, 'Tomek');
-- INSERT INTO flowers (id, flower_name, user_id) VALUES (101, 'Roza', 1), (102, 'Tulipan', 1), (103, 'Kaktus', 1), (104, 'Fikus', 1), (105, 'Bratek', 1);

DROP TABLE IF EXISTS user_flowers;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS flowers;
CREATE TABLE flowers (
                         id INT NOT NULL AUTO_INCREMENT,
                         flower_name VARCHAR(255) NOT NULL,
                         user_id INT,
                         PRIMARY KEY (id)
);

CREATE TABLE users (
                       id INT NOT NULL AUTO_INCREMENT,
                       name VARCHAR(255) NOT NULL,
                       flower_id INT,
                       PRIMARY KEY (id),
                       FOREIGN KEY (flower_id) REFERENCES flowers(id)
);
INSERT INTO flowers (flower_name) VALUES ('Narcyz'), ('Roza'), ('Hiacynt'), ('Przebisnieg'), ('Tulipan');
INSERT INTO users (name, flower_id) VALUES ('Tomek', 1);
INSERT INTO users (name, flower_id) VALUES ('Ania', 2);

CREATE TABLE user_flowers (
                              user_id INT NOT NULL,
                              flower_id INT NOT NULL,
                              PRIMARY KEY (user_id, flower_id),
                              FOREIGN KEY (user_id) REFERENCES users(id),
                              FOREIGN KEY (flower_id) REFERENCES flowers(id)
);

INSERT INTO user_flowers (user_id, flower_id) VALUES (1, 1);
INSERT INTO user_flowers (user_id, flower_id) VALUES (1, 2);
INSERT INTO user_flowers (user_id, flower_id) VALUES (2, 1);