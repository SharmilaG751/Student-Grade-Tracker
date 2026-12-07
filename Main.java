import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner s = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = s.nextInt();
        s.nextLine(); // Consume the newline character

        if(findStudent(id) != null) {
            Ststem.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        Sting naem = s.nextLine();

        System.out.print("Enter Marks (0-100): ");
        double marks = s.nextDouble();

        if(marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        students.add(new Student(id, name, marks));
        System.out.println("Student added successfully!");
    }  

    static Student findStudent(int id) {
        for(Student s : students) {
            if(s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    static void displayStudents() {
        if(students.isEmpty()) {
            System.out.println("No student records found. ");
            return;
        }

        System.out.println("\nID       Name              Marks");
        System.out.println("---------------------------------------");
        
        for (Student s : students) {
            s.disokay();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID : ");
        int id = s.nextInt();

        Student s = findStudent(id);

        if(s != null) {
            System.out.println("\nStudent Found: ");
            System.out.println("ID: " +s.getId());
            System.out.println("Name: " +s.getName());
            System.out.println("Marks: " +s.getMarks());
        }
        else {
            System.out.println("Student not found! ");
        }
    }
    
}