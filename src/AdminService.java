import java.sql.*;

public class AdminService {

    public void processApplications() {
        try (Connection conn = Database.getConnection()) {

            String sql = "SELECT a.app_id, s.marks, c.cut_off " +
                         "FROM Applications a " +
                         "JOIN Students s ON a.student_id=s.student_id " +
                         "JOIN Courses c ON a.course_id=c.course_id";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int appId = rs.getInt("app_id");
                int marks = rs.getInt("marks");
                int cutOff = rs.getInt("cut_off");

                String status = (marks >= cutOff) ? "APPROVED" : "REJECTED";

                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE Applications SET status=? WHERE app_id=?");

                ps2.setString(1, status);
                ps2.setInt(2, appId);
                ps2.executeUpdate();
            }

            System.out.println("\n✔ All applications processed!");

        } catch (Exception e) {
            System.out.println("\n❌ Error in processing.");
            e.printStackTrace();
        }
    }
}
