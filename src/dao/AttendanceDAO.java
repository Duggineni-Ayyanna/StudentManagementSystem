package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AttendanceDAO {

    public void markAttendance(int studentId, int courseId, String date, String status) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "INSERT INTO attendance (student_id, course_id, attendance_date, status) VALUES (?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setString(3, date);
            ps.setString(4, status);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Attendance marked successfully.");
            } else {
                System.out.println("Failed to mark attendance.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    public void deleteAttendance(int attendanceId) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "DELETE FROM attendance WHERE attendance_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, attendanceId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Attendance record deleted.");
            } else {
                System.out.println("No record found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    // ---------- JOIN: attendance history for a course, with student names ----------
    public void viewAttendanceByCourse(int courseId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT a.attendance_id, s.name AS student_name, a.attendance_date, a.status " +
                    "FROM attendance a " +
                    "JOIN students s ON a.student_id = s.student_id " +
                    "WHERE a.course_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, courseId);
            rs = ps.executeQuery();

            System.out.println("AttID\tStudent\t\tDate\t\tStatus");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("attendance_id") + "\t" +
                        rs.getString("student_name") + "\t" +
                        rs.getDate("attendance_date") + "\t" +
                        rs.getString("status")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, rs);
        }
    }

    // ---------- attendance percentage, calculated in Java (no SQL aggregate needed) ----------
    public void calculateAttendancePercentage(int studentId, int courseId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT status FROM attendance WHERE student_id = ? AND course_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            rs = ps.executeQuery();

            int totalClasses = 0;
            int presentCount = 0;

            while (rs.next()) {
                totalClasses = totalClasses + 1;
                String status = rs.getString("status");
                if (status.equalsIgnoreCase("Present")) {
                    presentCount = presentCount + 1;
                }
            }

            if (totalClasses == 0) {
                System.out.println("No attendance records found.");
            } else {
                double percentage = (presentCount * 100.0) / totalClasses;
                System.out.println("Total Classes: " + totalClasses);
                System.out.println("Present: " + presentCount);
                System.out.println("Attendance Percentage: " + percentage + "%");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, rs);
        }
    }

    private void closeAll(Connection con, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) {
        }
        try {
            if (ps != null) ps.close();
        } catch (SQLException e) {
        }
        try {
            if (con != null) con.close();
        } catch (SQLException e) {
        }
    }
}
