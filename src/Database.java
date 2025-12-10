import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    static {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("✔ MySQL Driver Loaded!");
        } catch (Exception e) {
            System.out.println("❌ Driver Load Failed!");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college_admission",
                    "root",
                    ""
            );
        } catch (Exception e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
