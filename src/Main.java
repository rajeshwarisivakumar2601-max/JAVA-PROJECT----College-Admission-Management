import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService ss = new StudentService();
        ApplicationService as = new ApplicationService();
        AdminService ads = new AdminService();
        ReportGenerator rg = new ReportGenerator();

        while (true) {
            System.out.println("\n===================================");
            System.out.println("       COLLEGE ADMISSION SYSTEM     ");
            System.out.println("===================================");
            System.out.println("1. Register Student");
            System.out.println("2. Apply for Course");
            System.out.println("3. Admin – Process Applications");
            System.out.println("4. Generate Admission List (CSV)");
            System.out.println("5. Generate Admission List (PDF)");
            System.out.println("6. Exit");
            System.out.print("\nEnter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    ss.registerStudent(name, email, marks, category);
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    as.applyCourse(sid, cid);
                    break;

                case 3:
                    ads.processApplications();
                    break;

                case 4:
                    rg.generateCSV();
                    break;

                case 5:
                    rg.generatePDF();
                    break;

                case 6:
                    System.out.println("\nExiting...");
                    System.exit(0);
            }
        }
    }
}
