import java.sql.*;

public class StudentService {

    public void registerStudent(String name, String email, int marks, String category) {
        try (Connection conn = Database.getConnection()) {

            String sql = "INSERT INTO Students(name, email, marks, category) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, marks);
            ps.setString(4, category);

            ps.executeUpdate();

            System.out.println("\n✔ Student registered successfully!");

        } catch (Exception e) {
            System.out.println("\n❌ Registration failed.");
            e.printStackTrace();
        }
    }
}
