import dao.StudentDAO;
import dao.CourseDAO;
import dao.EnrollmentDAO;
import dao.AttendanceDAO;
import dao.MarksDAO;
import dao.ResultDAO;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO studentDAO = new StudentDAO();
    static CourseDAO courseDAO = new CourseDAO();
    static EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    static AttendanceDAO attendanceDAO = new AttendanceDAO();
    static MarksDAO marksDAO = new MarksDAO();
    static ResultDAO resultDAO = new ResultDAO();

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM (JDBC/MySQL)");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("---------------- MAIN MENU ----------------");
            System.out.println("1. Student Registration");
            System.out.println("2. Course Enrollment");
            System.out.println("3. Attendance Management");
            System.out.println("4. Marks Entry");
            System.out.println("5. Result Generation");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    courseEnrollmentMenu();
                    break;
                case 3:
                    attendanceMenu();
                    break;
                case 4:
                    marksMenu();
                    break;
                case 5:
                    resultMenu();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    // ============================================================
    // 1. STUDENT REGISTRATION
    // ============================================================
    static void studentMenu() {
        System.out.println();
        System.out.println("-- Student Registration --");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. View Student by ID");
        System.out.println("5. View All Students");
        System.out.println("0. Back");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();
                System.out.print("Address: ");
                String address = sc.nextLine();
                studentDAO.addStudent(name, email, phone, address);
                break;
            case 2:
                System.out.print("Student ID to update: ");
                int updateId = Integer.parseInt(sc.nextLine());
                System.out.print("New Name: ");
                String uName = sc.nextLine();
                System.out.print("New Email: ");
                String uEmail = sc.nextLine();
                System.out.print("New Phone: ");
                String uPhone = sc.nextLine();
                System.out.print("New Address: ");
                String uAddress = sc.nextLine();
                studentDAO.updateStudent(updateId, uName, uEmail, uPhone, uAddress);
                break;
            case 3:
                System.out.print("Student ID to delete: ");
                int deleteId = Integer.parseInt(sc.nextLine());
                studentDAO.deleteStudent(deleteId);
                break;
            case 4:
                System.out.print("Student ID: ");
                int viewId = Integer.parseInt(sc.nextLine());
                studentDAO.viewStudentById(viewId);
                break;
            case 5:
                studentDAO.viewAllStudents();
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ============================================================
    // 2. COURSE ENROLLMENT
    // ============================================================
    static void courseEnrollmentMenu() {
        System.out.println();
        System.out.println("-- Course Enrollment --");
        System.out.println("1. Add Course");
        System.out.println("2. Update Course");
        System.out.println("3. Delete Course");
        System.out.println("4. View All Courses");
        System.out.println("5. Enroll Student in a Course");
        System.out.println("6. View All Enrollments");
        System.out.println("7. View Courses for a Student");
        System.out.println("8. Delete Enrollment");
        System.out.println("0. Back");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Course name: ");
                String cName = sc.nextLine();
                System.out.print("Duration (months): ");
                int duration = Integer.parseInt(sc.nextLine());
                System.out.print("Fee: ");
                double fee = Double.parseDouble(sc.nextLine());
                courseDAO.addCourse(cName, duration, fee);
                break;
            case 2:
                System.out.print("Course ID to update: ");
                int cId = Integer.parseInt(sc.nextLine());
                System.out.print("New name: ");
                String ucName = sc.nextLine();
                System.out.print("New duration (months): ");
                int uDuration = Integer.parseInt(sc.nextLine());
                System.out.print("New fee: ");
                double uFee = Double.parseDouble(sc.nextLine());
                courseDAO.updateCourse(cId, ucName, uDuration, uFee);
                break;
            case 3:
                System.out.print("Course ID to delete: ");
                int delCId = Integer.parseInt(sc.nextLine());
                courseDAO.deleteCourse(delCId);
                break;
            case 4:
                courseDAO.viewAllCourses();
                break;
            case 5:
                System.out.print("Student ID: ");
                int studentId = Integer.parseInt(sc.nextLine());
                System.out.print("Course ID: ");
                int courseId = Integer.parseInt(sc.nextLine());
                enrollmentDAO.enrollStudent(studentId, courseId);
                break;
            case 6:
                enrollmentDAO.viewAllEnrollments();
                break;
            case 7:
                System.out.print("Student ID: ");
                int sId = Integer.parseInt(sc.nextLine());
                enrollmentDAO.viewEnrollmentsByStudent(sId);
                break;
            case 8:
                System.out.print("Enrollment ID to delete: ");
                int enrollId = Integer.parseInt(sc.nextLine());
                enrollmentDAO.deleteEnrollment(enrollId);
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ============================================================
    // 3. ATTENDANCE MANAGEMENT
    // ============================================================
    static void attendanceMenu() {
        System.out.println();
        System.out.println("-- Attendance Management --");
        System.out.println("1. Mark Attendance");
        System.out.println("2. View Attendance for a Course");
        System.out.println("3. Attendance % for a Student in a Course");
        System.out.println("4. Delete Attendance Record");
        System.out.println("0. Back");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Student ID: ");
                int studentId = Integer.parseInt(sc.nextLine());
                System.out.print("Course ID: ");
                int courseId = Integer.parseInt(sc.nextLine());
                System.out.print("Date (yyyy-MM-dd): ");
                String date = sc.nextLine();
                System.out.print("Status (Present/Absent): ");
                String status = sc.nextLine();
                attendanceDAO.markAttendance(studentId, courseId, date, status);
                break;
            case 2:
                System.out.print("Course ID: ");
                int cId = Integer.parseInt(sc.nextLine());
                attendanceDAO.viewAttendanceByCourse(cId);
                break;
            case 3:
                System.out.print("Student ID: ");
                int sId = Integer.parseInt(sc.nextLine());
                System.out.print("Course ID: ");
                int scId = Integer.parseInt(sc.nextLine());
                attendanceDAO.calculateAttendancePercentage(sId, scId);
                break;
            case 4:
                System.out.print("Attendance ID to delete: ");
                int attId = Integer.parseInt(sc.nextLine());
                attendanceDAO.deleteAttendance(attId);
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ============================================================
    // 4. MARKS ENTRY
    // ============================================================
    static void marksMenu() {
        System.out.println();
        System.out.println("-- Marks Entry --");
        System.out.println("1. Add Marks");
        System.out.println("2. Update Marks");
        System.out.println("3. View Marks for a Course");
        System.out.println("4. View Marks for a Student");
        System.out.println("5. Delete Marks Record");
        System.out.println("0. Back");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Student ID: ");
                int studentId = Integer.parseInt(sc.nextLine());
                System.out.print("Course ID: ");
                int courseId = Integer.parseInt(sc.nextLine());
                System.out.print("Exam name (e.g. Midterm, Final): ");
                String examName = sc.nextLine();
                System.out.print("Marks obtained: ");
                double obtained = Double.parseDouble(sc.nextLine());
                System.out.print("Max marks: ");
                double max = Double.parseDouble(sc.nextLine());
                marksDAO.addMarks(studentId, courseId, examName, obtained, max);
                break;
            case 2:
                System.out.print("Mark ID to update: ");
                int markId = Integer.parseInt(sc.nextLine());
                System.out.print("New marks obtained: ");
                double newMarks = Double.parseDouble(sc.nextLine());
                marksDAO.updateMarks(markId, newMarks);
                break;
            case 3:
                System.out.print("Course ID: ");
                int cId = Integer.parseInt(sc.nextLine());
                marksDAO.viewMarksByCourse(cId);
                break;
            case 4:
                System.out.print("Student ID: ");
                int sId = Integer.parseInt(sc.nextLine());
                marksDAO.viewMarksByStudent(sId);
                break;
            case 5:
                System.out.print("Mark ID to delete: ");
                int delMarkId = Integer.parseInt(sc.nextLine());
                marksDAO.deleteMarks(delMarkId);
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // ============================================================
    // 5. RESULT GENERATION
    // ============================================================
    static void resultMenu() {
        System.out.println();
        System.out.println("-- Result Generation --");
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(sc.nextLine());
        resultDAO.generateResult(studentId);
    }
}
