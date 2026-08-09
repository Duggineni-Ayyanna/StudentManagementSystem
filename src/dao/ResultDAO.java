package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultDAO {

    // Groups marks by course for a student and shows total, percentage and grade
    public void generateResult(int studentId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT c.course_name, SUM(m.marks_obtained) AS total_obtained, SUM(m.max_marks) AS total_max " +
                    "FROM marks m " +
                    "JOIN courses c ON m.course_id = c.course_id " +
                    "WHERE m.student_id = ? " +
                    "GROUP BY c.course_name";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            boolean found = false;
            System.out.println("Course\t\t\tObtained\tMax\tPercentage\tGrade");

            while (rs.next()) {
                found = true;
                String courseName = rs.getString("course_name");
                double totalObtained = rs.getDouble("total_obtained");
                double totalMax = rs.getDouble("total_max");

                double percentage = 0.0;
                if (totalMax > 0) {
                    percentage = (totalObtained * 100.0) / totalMax;
                }

                String grade = calculateGrade(percentage);

                System.out.println(
                        courseName + "\t" +
                        totalObtained + "\t\t" +
                        totalMax + "\t" +
                        percentage + "%\t" +
                        grade
                );
            }

            if (!found) {
                System.out.println("No marks found for this student.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            closeAll(con, ps, rs);
        }
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F";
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
