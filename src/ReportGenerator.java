import java.io.*;
import java.sql.*;

public class ReportGenerator {

    public void generateCSV() {
        try (Connection conn = Database.getConnection()) {

            String sql = "SELECT s.name, c.course_name, a.merit_score, a.status " +
                         "FROM Applications a " +
                         "JOIN Students s ON a.student_id=s.student_id " +
                         "JOIN Courses c ON a.course_id=c.course_id";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            File dir = new File("output");
            if (!dir.exists()) dir.mkdir();

            try (FileWriter fw = new FileWriter("output/admission_list.csv")) {
                fw.write("Name,Course,Merit Score,Status\n");
                while (rs.next()) {
                    fw.write(String.format("%s,%s,%d,%s\n",
                            rs.getString(1),
                            rs.getString(2),
                            rs.getInt(3),
                            rs.getString(4)));
                }
            }

            System.out.println("\n✔ CSV Exported: output/admission_list.csv");

        } catch (Exception e) {
            System.out.println("\n❌ Error generating CSV.");
            e.printStackTrace();
        }
    }

    // optional stub so Main can still call it without errors:
    public void generatePDF() {
        System.out.println("PDF export not available (iText library not found). Use CSV instead.");
    }
}
