import java.util.*;

// =========================
//     PERSON CLASS
// =========================
class Person {
    String name;

    public Person() {}

    public Person(String name) {
        this.name = name;
    }
}

// =========================
//     STUDENT CLASS
// =========================
class Student extends Person {

    int rollNo;
    String course;
    double marks;
    char grade;

    // Default Constructor
    public Student() {}

    // Parameterized Constructor
    public Student(int rollNo, String name, String course, double marks) {
        super(name);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    // Input Details
    public void inputDetails(Scanner sc) {
        System.out.print("Enter Roll No: ");
        this.rollNo = sc.nextInt();
        sc.nextLine(); // flush

        System.out.print("Enter Name: ");
        this.name = sc.nextLine();

        System.out.print("Enter Course: ");
        this.course = sc.nextLine();

        System.out.print("Enter Marks: ");
        this.marks = sc.nextDouble();

        // Marks validation
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Setting marks to 0.");
            this.marks = 0;
        }

        calculateGrade();
    }

    // Calculate Grade
    public void calculateGrade() {
        if (marks >= 90)
            grade = 'A';
        else if (marks >= 75)
            grade = 'B';
        else if (marks >= 50)
            grade = 'C';
        else
            grade = 'D';
    }

    // Display Details
    public void displayDetails() {
        System.out.println("\nRoll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

// =========================
//     MAIN SYSTEM CLASS
// =========================
public class StudentRecordSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice = 0;

        while (choice != 3) {

            System.out.println("\n===== Student Record Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        Student s = new Student();
                        s.inputDetails(sc);
                        students.add(s);
                        break;

                    case 2:
                        if (students.isEmpty()) {
                            System.out.println("No student records available.");
                        } else {
                            for (Student stud : students) {
                                stud.displayDetails();
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Exiting the application. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.nextLine(); // clear buffer
            }
        }

        sc.close();
    }
}
