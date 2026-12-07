/*import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner s = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = s.nextInt();
        s.nextLine(); // Consume the newline character

        if(findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = s.nextLine();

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
            s.display();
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

    static void updateStudent() {
        System.out.print("Enter Student ID: ");
        int id = s.nextInt();
        s.nextLine();
        Student s = findStudent(id);
        if(s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = s.nextLine();

        System.out.print("Enter New Marks: ");
        double marks = s.nextDouble();

        if(marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        s.setName(name);
        s.setMarks(marks);

        System.out.println("Student record updated successfully!");

    }

    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int id = s.nextInt();

        Student s = findStudent(id);

        if(s != null) {
            students.remove(s);
            System.out.println("Student deleted successfully!");
        }
        else{
            System.out.println("Student not found!");
        }
    }

    static void calculateAverage() {
        if(students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        double average = total / students.size();

        System.out.printf("Average Marks: %.2f%n", average);
    }

    static void highestLowest() {
        if(students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        Student highest = students.get(0);
        Student lowest = students.get(0);

        for(Student s : students) {
            if(s.getMarks() > highest.getMarks()) {
                highest = s;
            }

            if(s.getMarks() < lowest.getMarks()) {
                lowest = s;
            }
        }

        System.out.println("\nHighest Scoring Student: ");
        System.out.println(highest.getName() +" - " +highest.getMarks());

        System.out.println("\nLowest Scoring Student: ");
        System.out.println(lowest.getName() +" - " +lowest.getMarks());
    
    }

    static void summaryReport() {
        if(students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n============= SUMMARY REPORT =============");

        System.out.println("Total Students: " +students.size());

        calculateAverage();
        highestLowest();

        System.out.println("==========================================");

    }

    public static void main(String[] args) {
        int choice;

        do{
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Calculate Average");
            System.out.println("7. Highest and Lowest Marks");
            System.out.println("8. Summary Report");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = s.nextInt();

            switch(choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    calculateAverage();
                    break;

                case 7:
                    highestLowest();
                    break;

                case 8:
                    summaryReport();
                    break;

                case 9:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");     
            }

        }while(choice != 9);
        
        s.close();

        }
}
*/


import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (0-100): ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        students.add(new Student(id, name, marks));

        System.out.println("Student added successfully!");
    }

    // Find Student
    static Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Display All Students
    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\nID         Name                 Marks");
        System.out.println("---------------------------------------------");

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            System.out.println("\nStudent Found:");
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Marks: " + s.getMarks());
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update Student
    static void updateStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        s.setName(name);
        s.setMarks(marks);

        System.out.println("Student updated successfully!");
    }

    // Delete Student
    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Calculate Average
    static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        double average = total / students.size();

        System.out.printf("Average Marks: %.2f%n", average);
    }

    // Find Highest and Lowest Marks
    static void highestLowest() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > highest.getMarks()) {
                highest = s;
            }

            if (s.getMarks() < lowest.getMarks()) {
                lowest = s;
            }
        }

        System.out.println("\nHighest Scoring Student:");
        System.out.println(highest.getName() + " - " + highest.getMarks());

        System.out.println("\nLowest Scoring Student:");
        System.out.println(lowest.getName() + " - " + lowest.getMarks());
    }

    // Summary Report
    static void summaryReport() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n========== SUMMARY REPORT ==========");

        System.out.println("Total Students: " + students.size());

        calculateAverage();
        highestLowest();

        System.out.println("====================================");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Calculate Average");
            System.out.println("7. Highest and Lowest Marks");
            System.out.println("8. Summary Report");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    calculateAverage();
                    break;

                case 7:
                    highestLowest();
                    break;

                case 8:
                    summaryReport();
                    break;

                case 9:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}