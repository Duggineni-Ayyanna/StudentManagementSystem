package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EnrollmentDAO {

    // ---------- ENROLL (uses a TRANSACTION) ----------
    public void enrollStudent(int studentId, int courseId) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // start transaction

            String sql = "INSERT INTO enrollments (student_id, course_id, enrollment_date) VALUES (?, ?, CURDATE())";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.executeUpdate();

            con.commit(); // save changes
            System.out.println("Student enrolled successfully.");
        } catch (SQLException e) {
            try {
                if (con != null) {
                    con.rollback(); // undo changes if something went wrong
                    System.out.println("Enrollment failed, changes rolled back.");
                }
            } catch (SQLException ex) {
                System.out.println("Rollback error: " + ex.getMessage());
            }
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (con != null) con.setAutoCommit(true);
            } catch (SQLException e) {
            }
            closeAll(con, ps, null);
        }
    }

    public void deleteEnrollment(int enrollmentId) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "DELETE FROM enrollments WHERE enrollment_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, enrollmentId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Enrollment deleted successfully.");
            } else {
                System.out.println("No enrollment found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    // ---------- JOIN: all enrollments with student name and course name ----------
    public void viewAllEnrollments() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            st = con.createStatement();
            String sql = "SELECT e.enrollment_id, s.name AS student_name, c.course_name, e.enrollment_date " +
                    "FROM enrollments e " +
                    "JOIN students s ON e.student_id = s.student_id " +
                    "JOIN courses c ON e.course_id = c.course_id";
            rs = st.executeQuery(sql);

            System.out.println("EnrollID\tStudent\t\tCourse\t\t\tDate");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("enrollment_id") + "\t\t" +
                        rs.getString("student_name") + "\t" +
                        rs.getString("course_name") + "\t" +
                        rs.getDate("enrollment_date")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, st, rs);
        }
    }

    // ---------- JOIN: courses a specific student is enrolled in ----------
    public void viewEnrollmentsByStudent(int studentId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT c.course_name, c.fee, e.enrollment_date " +
                    "FROM enrollments e " +
                    "JOIN courses c ON e.course_id = c.course_id " +
                    "WHERE e.student_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            System.out.println("Course\t\t\tFee\t\tEnrolled On");
            while (rs.next()) {
                System.out.println(
                        rs.getString("course_name") + "\t" +
                        rs.getDouble("fee") + "\t" +
                        rs.getDate("enrollment_date")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, rs);
        }
    }

    private void closeAll(Connection con, Statement st, ResultSet rs) {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) {
        }
        try {
            if (st != null) st.close();
        } catch (SQLException e) {
        }
        try {
            if (con != null) con.close();
        } catch (SQLException e) {
        }
    }
}
