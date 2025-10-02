# Employee JDBC App

Simple Java console app demonstrating CRUD (JDBC + MySQL).

## What this repo contains
- `pom.xml`
- `src/main/java/com/example/jdbc/...` (DBConfig, DBConnection, Employee, EmployeeDAO, Main)
- `src/main/resources/config.properties.example`

## Database 
The `employees` table structure:

CREATE TABLE employees (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  email VARCHAR(150) UNIQUE,
  department VARCHAR(100),
  salary DOUBLE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

## Project Structure

employee-jdbc-app/
 ├─ pom.xml
 └─ src/
    ├─ main/
    │  ├─ java/
    │  │  └─ com/
    │  │     └─ example/
    │  │        └─ jdbc/
    │  │           ├─ DBConfig.java
    │  │           ├─ DBConnection.java
    │  │           ├─ Employee.java
    │  │           ├─ EmployeeDAO.java
    │  │           └─ Main.java
    │  └─ resources/
    │     └─ config.properties.example  
    |-README.md
    |-.gitignore

## Sample output (simulated)
**Add employee**
```
Added: Employee{id=1, name='Yasin Malik', email='yasinm@gmail.com', department='IT', salary=50000.0'}
```
**View all employees**
```
Employees:
Employee{id=1, name='Yasin Malik', email='john.doe@example.com', department='IT', salary=50000.0'}
Employee{id=2, name='Khan', email='khan@gmail.com', department='HR', salary=45000.0'}
```