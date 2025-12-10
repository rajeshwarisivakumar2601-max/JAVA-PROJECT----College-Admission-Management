import java.sql.*;

public class ApplicationService {

    public void applyCourse(int studentId, int courseId) {
        try (Connection conn = Database.getConnection()) {

            // get student marks
            PreparedStatement ps1 = conn.prepareStatement("SELECT marks FROM Students WHERE student_id=?");
            ps1.setInt(1, studentId);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                System.out.println("\n❌ Student not found.");
                return;
            }

            int marks = rs.getInt("marks");
            int meritScore = marks; // simple merit = marks (you can improve this)

            String sql = "INSERT INTO Applications(student_id, course_id, merit_score) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setInt(3, meritScore);

            ps.executeUpdate();

            System.out.println("\n✔ Application submitted! Merit Score: " + meritScore);

        } catch (Exception e) {
            System.out.println("\n❌ Error submitting application.");
            e.printStackTrace();
        }
    }
}
