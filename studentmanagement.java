import java.util.HashMap;
import java.util.Map;


abstract class Person {
    protected String name;
    protected String email;

    // Constructor
    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Abstract Method
    public abstract void displayInfo();
}


class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private char grade;

    // Constructor
    public Student(int rollNo, String name, String email, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    
    @Override
    public void displayInfo() {
        System.out.println("Student Info:");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("------------------");
    }

    
    public void displayInfo(String message) {
        displayInfo();
        System.out.println("Note: " + message);
    }

    // Grade Calculation
    private void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 60) grade = 'C';
        else grade = 'D';
    }

    // Getter and Setter
    public int getRollNo() { return rollNo; }
    public void setMarks(double marks) {
        this.marks = marks;
        calculateGrade();
    }
}


interface RecordActions {
    void addStudent(Student student);
    void deleteStudent(int rollNo);
    void updateStudent(int rollNo, double newMarks);
    void viewStudents();
}


class StudentManager implements RecordActions {
    private Map<Integer, Student> studentDatabase = new HashMap<>();

    @Override
    public void addStudent(Student student) {
        if (studentDatabase.containsKey(student.getRollNo())) {
            System.out.println(" Error: Student with Roll No " + student.getRollNo() + " already exists!");
        } else {
            studentDatabase.put(student.getRollNo(), student);
            System.out.println(" Student Added Successfully!");
        }
    }

    @Override
    public void deleteStudent(int rollNo) {
        if (studentDatabase.remove(rollNo) != null)
            System.out.println("Student Deleted Successfully!");
        else
            System.out.println(" Student Not Found!");
    }

    @Override
    public void updateStudent(int rollNo, double newMarks) {
        Student s = studentDatabase.get(rollNo);
        if (s != null) {
            s.setMarks(newMarks);
            System.out.println(" Student Update Successful!");
        } else {
            System.out.println(" Student Not Found!");
        }
    }

    @Override
    public void viewStudents() {
        if (studentDatabase.isEmpty()) {
            System.out.println(" No Student Records Available.");
            return;
        }
        for (Student student : studentDatabase.values()) {
            student.displayInfo();
        }
    }
}


public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Creating Student Objects
        Person s1 = new Student(101, "Ankit", "ankit@mail.com", "B.Tech", 88);
        Person s2 = new Student(102, "Riya", "riya@mail.com", "M.Tech", 92);

        // Adding Students
        manager.addStudent((Student)s1);
        manager.addStudent((Student)s2);

        // Try adding duplicate student
        manager.addStudent((Student)s1);

        // Display Students
        manager.viewStudents();

        // Method Overloading Demonstration
        ((Student)s1).displayInfo("This is an overloaded method!");

        // Update Student Marks
        manager.updateStudent(101, 95);

        // Display Updated Data
        manager.viewStudents();
    }
}
