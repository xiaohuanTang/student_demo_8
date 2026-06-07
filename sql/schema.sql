CREATE DATABASE IF NOT EXISTS week8_aop DEFAULT CHARACTER SET utf8mb4;
USE week8_aop;
DROP TABLE IF EXISTS operation_log;
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(30) NOT NULL,
    gender VARCHAR(10) NOT NULL,
    age INT NOT NULL,
    major VARCHAR(50) NOT NULL
);
CREATE TABLE operation_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    operation VARCHAR(100),
    method_name VARCHAR(150),
    request_args TEXT,
    cost_time BIGINT,
    result_status VARCHAR(20),
    error_message TEXT,
    create_time DATETIME
);
