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
    }  
}