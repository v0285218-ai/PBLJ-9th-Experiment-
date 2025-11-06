// PartA.java
// Models: Student and Course

class Course {
    int courseId;
    String name;
    String duration;

    Course(int courseId, String name, String duration) {
        this.courseId = courseId;
        this.name = name;
        this.duration = duration;
    }

    public String toString() {
        return "Course ID: " + courseId + ", Name: " + name + ", Duration: " + duration;
    }
}

class Student {
    int studentId;
    String name;
    Course course;
    double balance;

    Student(int studentId, String name, Course course, double balance) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.balance = balance;
    }

    public String toString() {
        return "Student ID: " + studentId + ", Name: " + name +
                ", Course: " + (course != null ? course.name : "None") +
                ", Balance: " + balance;
    }
}
