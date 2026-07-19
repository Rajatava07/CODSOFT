import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class StudentManagementSystem {
    // This list temporarily holds the data while the program is running
    private List<Student> students;
    // This is the file where the data will be permanently saved
    private final String FILE_NAME = "students_data.ser";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadStudentsFromFile(); // Loads existing data immediately when the app starts
    }

    // --- Core Methods ---

    public boolean addStudent(Student student) {
        // Prevent duplicate roll numbers
        if (searchStudent(student.getRollNumber()) != null) {
            return false; 
        }
        students.add(student);
        saveStudentsToFile(); // Save immediately after a change
        return true;
    }

    public boolean removeStudent(String rollNumber) {
        Student student = searchStudent(rollNumber);
        if (student != null) {
            students.remove(student);
            saveStudentsToFile();
            return true;
        }
        return false;
    }

    public Student searchStudent(String rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber().equalsIgnoreCase(rollNumber)) {
                return student;
            }
        }
        return null; // Returns null if no match is found
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students currently in the system.");
        } else {
            for (Student student : students) {
                System.out.println(student.toString());
            }
        }
    }

    public boolean updateStudent(String rollNumber, String newName, String newGrade, String newEmail) {
        Student student = searchStudent(rollNumber);
        if (student != null) {
            student.setName(newName);
            student.setGrade(newGrade);
            student.setEmail(newEmail);
            saveStudentsToFile();
            return true;
        }
        return false;
    }

    // --- Data Persistence (File Storage) ---

    // Saves the ArrayList directly to a file using ObjectOutputStream
    private void saveStudentsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Critical Error: Could not save student data -> " + e.getMessage());
        }
    }

    // Loads the ArrayList from the file using ObjectInputStream
    @SuppressWarnings("unchecked")
    private void loadStudentsFromFile() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                students = (List<Student>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Critical Error: Could not load student data -> " + e.getMessage());
            }
        }
    }
}