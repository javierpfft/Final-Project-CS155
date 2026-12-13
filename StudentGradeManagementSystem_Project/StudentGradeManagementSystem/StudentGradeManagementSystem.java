import java.util.Scanner;

/**
 * Student Grade Management System
 * Stores student names and grades in parallel one-dimensional arrays.
 */
public class StudentGradeManagementSystem {

    private static final int MAX_STUDENTS = 50;
    private static final Scanner input = new Scanner(System.in);

    // Parallel 1D arrays: the same index represents the same student.
    private static final String[] studentNames = new String[MAX_STUDENTS];
    private static final int[] studentGrades = new int[MAX_STUDENTS];
    private static int studentCount = 0;

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("Welcome to Student Grade Management System!");

        while (running) {
            displayMenu();
            int choice = readInteger("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    findStudentGrade();
                    break;
                case 4:
                    calculateClassAverage();
                    break;
                case 5:
                    findHighestAndLowestGrades();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number from 1 to 6.");
            }
        }

        input.close();
    }

    // Displays the program's main menu.
    public static void displayMenu() {
        System.out.println();
        System.out.println("1. Add Student and Grade");
        System.out.println("2. Display All Students and Grades");
        System.out.println("3. Find a Student's Grade");
        System.out.println("4. Calculate Class Average");
        System.out.println("5. Find Highest and Lowest Grades");
        System.out.println("6. Exit");
    }

    // Reads an integer without crashing if the user enters text.
    public static int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
    }

    // Adds one student, provided that the maximum capacity is not reached.
    public static void addStudent() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("The system is full. No more students can be added.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        while (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            System.out.print("Enter student name: ");
            name = input.nextLine().trim();
        }

        int grade;
        while (true) {
            grade = readInteger("Enter student grade (0-100): ");
            if (grade >= 0 && grade <= 100) {
                break;
            }
            System.out.println("Invalid grade! Please enter a value between 0 and 100.");
        }

        studentNames[studentCount] = name;
        studentGrades[studentCount] = grade;
        studentCount++;

        System.out.println("Student and grade added successfully!");
    }

    // Displays every student currently stored in the arrays.
    public static void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No student records have been added yet.");
            return;
        }

        System.out.println();
        System.out.println("List of Students and Grades:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println(studentNames[i] + " - " + studentGrades[i]);
        }
    }

    // Searches for a student by name (not case-sensitive).
    public static void findStudentGrade() {
        if (studentCount == 0) {
            System.out.println("No student records are available to search.");
            return;
        }

        System.out.print("Enter student name to search: ");
        String searchName = input.nextLine().trim();

        for (int i = 0; i < studentCount; i++) {
            if (studentNames[i].equalsIgnoreCase(searchName)) {
                System.out.println(studentNames[i] + "'s Grade: " + studentGrades[i]);
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Calculates the average of all grades currently stored.
    public static void calculateClassAverage() {
        if (studentCount == 0) {
            System.out.println("No grades are available to calculate an average.");
            return;
        }

        int total = 0;
        for (int i = 0; i < studentCount; i++) {
            total += studentGrades[i];
        }

        double average = (double) total / studentCount;
        System.out.printf("Class Average: %.1f%n", average);
    }

    // Finds and displays the students with the highest and lowest grades.
    public static void findHighestAndLowestGrades() {
        if (studentCount == 0) {
            System.out.println("No grades are available to analyze.");
            return;
        }

        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 1; i < studentCount; i++) {
            if (studentGrades[i] > studentGrades[highestIndex]) {
                highestIndex = i;
            }
            if (studentGrades[i] < studentGrades[lowestIndex]) {
                lowestIndex = i;
            }
        }

        System.out.println("Highest Grade: " + studentNames[highestIndex]
                + " - " + studentGrades[highestIndex]);
        System.out.println("Lowest Grade: " + studentNames[lowestIndex]
                + " - " + studentGrades[lowestIndex]);
    }
}
