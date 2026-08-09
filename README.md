# Student Management System (Java + JDBC + MySQL)

A simple, beginner-friendly console application for a training institute to
manage students, courses, enrollments, attendance, and marks — built with
plain Java, JDBC, and MySQL.

## Modules
1. **Student Registration** — add / update / delete / view students
2. **Course Enrollment** — manage courses and enroll students in courses
3. **Attendance Management** — mark attendance, view records, calculate attendance %
4. **Marks Entry** — record and update exam marks
5. **Result Generation** — joins marks with courses to show total marks,
   percentage, and grade per course

## JDBC concepts used
| Concept | Where |
|---|---|
| CRUD operations | Every DAO class (insert / update / delete / select) |
| `PreparedStatement` | Every query that takes user input |
| Joins | `EnrollmentDAO`, `AttendanceDAO`, `MarksDAO`, `ResultDAO` all use plain `JOIN` |
| Transactions | `EnrollmentDAO.enrollStudent()` uses `setAutoCommit(false)`, `commit()`, and `rollback()` |

Everything else (attendance %, result percentage, grade) is calculated with
plain Java loops and if-else, not fancy SQL functions — so it's easy to follow.

## Project structure
```
StudentManagementSystem/
├── sql/
│   └── schema.sql          # database + tables + sample data
├── src/
│   ├── Main.java           # console menu, entry point
│   ├── db/
│   │   └── DBConnection.java
│   ├── model/
│   │   ├── Student.java
│   │   └── Course.java
│   └── dao/
│       ├── StudentDAO.java
│       ├── CourseDAO.java
│       ├── EnrollmentDAO.java
│       ├── AttendanceDAO.java
│       ├── MarksDAO.java
│       └── ResultDAO.java
├── lib/                     # put mysql-connector-j-x.x.x.jar here
└── README.md
```

## Setup

### 1. Create the database
```bash
mysql -u root -p < sql/schema.sql
```
This creates the `student_management_system` database with the
`students`, `courses`, `enrollments`, `attendance`, and `marks` tables
(plus 3 sample courses).

### 2. Get the MySQL JDBC driver
Download **mysql-connector-j** from
https://dev.mysql.com/downloads/connector/j/ and put the `.jar` file in `lib/`,
e.g. `lib/mysql-connector-j-9.1.0.jar`.

### 3. Set your MySQL username/password
Edit `src/db/DBConnection.java`:
```java
static String username = "root";
static String password = "your_password";
```

### 4. Compile
```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
```

### 5. Run
```bash
# Linux / macOS
java -cp "bin:lib/mysql-connector-j-9.1.0.jar" Main

# Windows
java -cp "bin;lib/mysql-connector-j-9.1.0.jar" Main
```

## Suggested test flow
1. Student Registration → Add Student (create 2–3 students)
2. Course Enrollment → View All Courses (3 are pre-loaded) or add your own
3. Course Enrollment → Enroll Student in a Course
4. Attendance Management → Mark Attendance (a few dates, Present/Absent)
5. Marks Entry → Add Marks (e.g. Midterm, Final)
6. Result Generation → enter the student ID to see totals, percentage, and grade
