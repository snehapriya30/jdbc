CREATE DATABASE college_db1;

USE college_db1;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    age INT,
    department VARCHAR(50),
    marks DOUBLE
);
select*from students;
