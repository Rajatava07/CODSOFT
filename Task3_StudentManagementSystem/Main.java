import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManagementSystem sms = new StudentManagementSystem();

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n==================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM     ");
            System.out.println("==================================");
            System.out.println("1. Add a New Student");
            System.out.println("2. Edit Student Information");
            System.out.println("3. Search for a Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Remove a Student");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addNewStudent();
                    break;
                case "2":
                    editStudent();
                    break;
                case "3":
                    searchStudent();
                    break;
                case "4":
                    System.out.println("\n--- All Students ---");
                    sms.displayAllStudents();
                    break;
                case "5":
                    removeStudent();
                    break;
                case "6":
                    System.out.println("\nExiting the system. Data has been saved. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("\n[!] Invalid input. Please enter a number between 1 and 6.");
            }
        }
        scanner.close();
    }

    // --- Core Operations ---

    private static void addNewStudent() {
        System.out.println("\n-- Add New Student --");
        String name = getValidInput("Enter Name: ");
        String rollNumber = getValidInput("Enter Roll Number: ");
        String grade = getValidInput("Enter Grade (e.g., A, B, 9.5): ");
        String email = getValidEmail("Enter Email: ");

        Student newStudent = new Student(name, rollNumber, grade, email);
        if (sms.addStudent(newStudent)) {
            System.out.println("\n[SUCCESS] Student added successfully!");
        } else {
            System.out.println("\n[ERROR] A student with Roll Number '" + rollNumber + "' already exists.");
        }
    }

    private static void editStudent() {
        System.out.println("\n-- Edit Student Information --");
        String rollNumber = getValidInput("Enter the Roll Number of the student to edit: ");
        
        if (sms.searchStudent(rollNumber) != null) {
            System.out.println("Student found. Please enter new details.");
            String newName = getValidInput("Enter New Name: ");
            String newGrade = getValidInput("Enter New Grade: ");
            String newEmail = getValidEmail("Enter New Email: ");

            sms.updateStudent(rollNumber, newName, newGrade, newEmail);
            System.out.println("\n[SUCCESS] Student information updated.");
        } else {
            System.out.println("\n[ERROR] Student with Roll Number '" + rollNumber + "' not found.");
        }
    }

    private static void searchStudent() {
        System.out.println("\n-- Search Student --");
        String rollNumber = getValidInput("Enter Roll Number to search: ");
        Student student = sms.searchStudent(rollNumber);
        
        if (student != null) {
            System.out.println("\n--- Student Found ---");
            System.out.println(student.toString());
        } else {
            System.out.println("\n[ERROR] Student not found.");
        }
    }

    private static void removeStudent() {
        System.out.println("\n-- Remove Student --");
        String rollNumber = getValidInput("Enter Roll Number to remove: ");
        
        if (sms.removeStudent(rollNumber)) {
            System.out.println("\n[SUCCESS] Student removed successfully.");
        } else {
            System.out.println("\n[ERROR] Student not found.");
        }
    }

    // --- Input Validation Methods ---

    // Ensures the user does not leave a required field empty
    private static String getValidInput(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                break;
            }
            System.out.println("[!] Validation Error: This field cannot be empty. Please try again.");
        }
        return input;
    }

    // Validates basic email format using a simple Regular Expression (Regex)
    private static String getValidEmail(String prompt) {
        String email;
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$"; 
        
        while (true) {
            email = getValidInput(prompt);
            if (email.matches(emailRegex)) {
                break;
            }
            System.out.println("[!] Validation Error: Invalid email format. Please try again (e.g., student@domain.com).");
        }
        return email;
    }
}
