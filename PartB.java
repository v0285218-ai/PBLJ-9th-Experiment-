// PartB.java
// Service Layer simulating CRUD and Fee Transaction

import java.util.*;

class StudentService {
    private Map<Integer, Student> students = new HashMap<>();
    private int nextStudentId = 1;

    // Simulating Dependency Injection
    public StudentService() {
        System.out.println("StudentService initialized (simulated DI)");
    }

    // Create
    public Student addStudent(String name, Course course, double balance) {
        Student s = new Student(nextStudentId++, name, course, balance);
        students.put(s.studentId, s);
        System.out.println("Student added successfully!");
        return s;
    }

    // Read
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students.values()) {
            System.out.println(s);
        }
    }

    // Update
    public void updateStudent(int id, String newName, Course newCourse) {
        Student s = students.get(id);
        if (s != null) {
            s.name = newName;
            s.course = newCourse;
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Delete
    public void deleteStudent(int id) {
        if (students.remove(id) != null)
            System.out.println("Student deleted successfully!");
        else
            System.out.println("Student not found.");
    }

    // Transaction simulation
    public void payFees(int id, double amount) {
        Student s = students.get(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        try {
            if (amount > s.balance) throw new Exception("Insufficient balance!");
            s.balance -= amount;
            System.out.println("Payment successful. Remaining balance: " + s.balance);
        } catch (Exception e) {
            System.out.println("Transaction failed: " + e.getMessage());
            System.out.println("Rolling back transaction...");
        }
    }

    public void refundFees(int id, double amount) {
        Student s = students.get(id);
        if (s != null) {
            s.balance += amount;
            System.out.println("Refund successful. New balance: " + s.balance);
        } else {
            System.out.println("Student not found.");
        }
    }
}
