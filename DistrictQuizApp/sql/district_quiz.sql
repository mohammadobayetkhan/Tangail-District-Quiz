CREATE DATABASE district_quiz;

USE district_quiz;

CREATE TABLE questions (
                           id INT PRIMARY KEY AUTO_INCREMENT,
                           question_text VARCHAR(500) NOT NULL,
                           option_a VARCHAR(255) NOT NULL,
                           option_b VARCHAR(255) NOT NULL,
                           option_c VARCHAR(255) NOT NULL,
                           option_d VARCHAR(255) NOT NULL,
                           correct_option CHAR(1) NOT NULL,
                           district VARCHAR(100) NOT NULL
);