package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MarksDAO {

    public void addMarks(int studentId, int courseId, String examName, double marksObtained, double maxMarks) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "INSERT INTO marks (student_id, course_id, exam_name, marks_obtained, max_marks) VALUES (?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setString(3, examName);
            ps.setDouble(4, marksObtained);
            ps.setDouble(5, maxMarks);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Marks added successfully.");
            } else {
                System.out.println("Failed to add marks.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    public void updateMarks(int markId, double marksObtained) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "UPDATE marks SET marks_obtained = ? WHERE mark_id = ?";
            ps = con.prepareStatement(sql);
            ps.setDouble(1, marksObtained);
            ps.setInt(2, markId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Marks updated successfully.");
            } else {
                System.out.println("No record found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    public void deleteMarks(int markId) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "DELETE FROM marks WHERE mark_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, markId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Marks record deleted.");
            } else {
                System.out.println("No record found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    // ---------- JOIN: marks for a course, with student names ----------
    public void viewMarksByCourse(int courseId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT m.mark_id, s.name AS student_name, m.exam_name, m.marks_obtained, m.max_marks " +
                    "FROM marks m " +
                    "JOIN students s ON m.student_id = s.student_id " +
                    "WHERE m.course_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, courseId);
            rs = ps.executeQuery();

            System.out.println("MarkID\tStudent\t\tExam\t\tMarks");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("mark_id") + "\t" +
                        rs.getString("student_name") + "\t" +
                        rs.getString("exam_name") + "\t" +
                        rs.getDouble("marks_obtained") + " / " + rs.getDouble("max_marks")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, rs);
        }
    }

    // ---------- JOIN: marks for a student, with course names ----------
    public void viewMarksByStudent(int studentId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT m.mark_id, c.course_name, m.exam_name, m.marks_obtained, m.max_marks " +
                    "FROM marks m " +
                    "JOIN courses c ON m.course_id = c.course_id " +
                    "WHERE m.student_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            System.out.println("MarkID\tCourse\t\t\tExam\t\tMarks");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("mark_id") + "\t" +
                        rs.getString("course_name") + "\t" +
                        rs.getString("exam_name") + "\t" +
                        rs.getDouble("marks_obtained") + " / " + rs.getDouble("max_marks")
                );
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
