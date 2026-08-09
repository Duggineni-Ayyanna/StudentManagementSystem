package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CourseDAO {

    public void addCourse(String courseName, int durationMonths, double fee) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "INSERT INTO courses (course_name, duration_months, fee) VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, courseName);
            ps.setInt(2, durationMonths);
            ps.setDouble(3, fee);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Course added successfully.");
            } else {
                System.out.println("Failed to add course.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    public void updateCourse(int courseId, String courseName, int durationMonths, double fee) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "UPDATE courses SET course_name = ?, duration_months = ?, fee = ? WHERE course_id = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, courseName);
            ps.setInt(2, durationMonths);
            ps.setDouble(3, fee);
            ps.setInt(4, courseId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Course updated successfully.");
            } else {
                System.out.println("No course found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    public void deleteCourse(int courseId) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String sql = "DELETE FROM courses WHERE course_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, courseId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Course deleted successfully.");
            } else {
                System.out.println("No course found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, null);
        }
    }

    public void viewAllCourses() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM courses");

            System.out.println("ID\tCourse Name\t\tDuration\tFee");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("course_id") + "\t" +
                        rs.getString("course_name") + "\t" +
                        rs.getInt("duration_months") + " months\t" +
                        rs.getDouble("fee")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, st, rs);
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
