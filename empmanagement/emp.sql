CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    employeeId INT PRIMARY KEY,
    employeeName VARCHAR(100),
    designation VARCHAR(50),
    salary DOUBLE,
    department VARCHAR(50)
);