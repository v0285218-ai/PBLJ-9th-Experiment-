// PartC.java
// Main class — Console-based menu simulation

import java.util.Scanner;

public class PartC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        Course c1 = new Course(1, "Java Basics", "3 months");
        Course c2 = new Course(2, "Spring + Hibernate", "4 months");

        while (true) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Pay Fees");
            System.out.println("6. Refund Fees");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Choose course (1.Java  2.Spring): ");
                    int c = sc.nextInt();
                    Course course = (c == 1) ? c1 : c2;
                    System.out.print("Enter balance: ");
                    double bal = sc.nextDouble();
                    service.addStudent(name, course, bal);
                    break;
                case 2:
                    service.viewStudents();
                    break;
                case 3:
                    System.out.print("Enter student ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new name: ");
                    String newName = sc.next();
                    System.out.print("Choose new course (1.Java 2.Spring): ");
                    int nc = sc.nextInt();
                    Course newCourse = (nc == 1) ? c1 : c2;
                    service.updateStudent(id, newName, newCourse);
                    break;
                case 4:
                    System.out.print("Enter student ID to delete: ");
                    int did = sc.nextInt();
                    service.deleteStudent(did);
                    break;
                case 5:
                    System.out.print("Enter student ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Enter amount to pay: ");
                    double amt = sc.nextDouble();
                    service.payFees(pid, amt);
                    break;
                case 6:
                    System.out.print("Enter student ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Enter amount to refund: ");
                    double ramt = sc.nextDouble();
                    service.refundFees(rid, ramt);
                    break;
                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
