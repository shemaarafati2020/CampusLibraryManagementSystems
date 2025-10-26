Campus Library Management System (with MySQL Integration)

1. Setup Database:
   CREATE DATABASE librarydb;
   USE librarydb;
   CREATE TABLE books (
       isbn VARCHAR(20) PRIMARY KEY,
       title VARCHAR(100),
       author VARCHAR(100),
       available BOOLEAN
   );
   CREATE TABLE members (
       id VARCHAR(20) PRIMARY KEY,
       name VARCHAR(100),
       max_loans INT,
       borrowed_books TEXT
   );

2. Requirements:
   - MySQL running on localhost
   - JDBC driver: mysql-connector-j.jar on classpath

3. Compile:
   javac -d out -cp ".;lib/mysql-connector-j.jar" src/com/university/library/**/*.java

4. Run:
   java -cp "out;lib/mysql-connector-j.jar" com.university.library.app.Main
