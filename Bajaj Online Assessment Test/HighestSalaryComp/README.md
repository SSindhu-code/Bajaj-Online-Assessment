# SQL Highest Salary Assignment

## Problem Statement
Find the highest salary that was credited **not on the 1st day of any month**, along with:
- **Salary**
- **Employee Name (First + Last)**
- **Age**
- **Department Name**

## Database Structure
Tables:
- **DEPARTMENT**
- **EMPLOYEE**
- **PAYMENTS**

## Setup Instructions

1. **Create a MySQL database**
   ```sql
   CREATE DATABASE company;
   USE company;
   ```

2. **Import the schema and data**
   ```bash
   mysql -u root -p company < database.sql
   ```

3. **Run Java Program**
    - You can either update your MySQL username & password in `src/Main.java` or set environment variables (preferred).
    - Environment variables supported: `DB_URL`, `DB_USER`, `DB_PASSWORD`.
    - Example (Windows PowerShell):
       ```powershell
       $env:DB_URL = 'jdbc:mysql://localhost:3306/company'
       $env:DB_USER = 'root'
       $env:DB_PASSWORD = 'your_password'
       javac -d out src\Main.java; java -cp out;mysql-connector-j-8.0.33.jar Main
       ```
    - Example (bash):
       ```bash
       export DB_URL='jdbc:mysql://localhost:3306/company'
       export DB_USER='root'
       export DB_PASSWORD='your_password'
       javac -d out src/Main.java && java -cp out:mysql-connector-j-8.0.33.jar Main
       ```

## Expected Output
```
SALARY: 74998.0
NAME: Emily Brown
AGE: 33
DEPARTMENT: Sales
```

## SQL Logic
```sql
SELECT 
    p.AMOUNT AS SALARY,
    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,
    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,
    d.DEPARTMENT_NAME
FROM PAYMENTS p
JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID
JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
WHERE DAY(p.PAYMENT_TIME) != 1
ORDER BY p.AMOUNT DESC
LIMIT 1;
```
