CREATE DATABASE gymdb;

USE gymdb;

CREATE TABLE members (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    membership_type VARCHAR(50)
);

CREATE TABLE trainers (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    specialty VARCHAR(100)
);

CREATE TABLE payments (
    id INT PRIMARY KEY,
    member_id INT,
    amount DOUBLE
);

CREATE TABLE attendance (
    id INT PRIMARY KEY,
    member_id INT,
    date VARCHAR(20)
);