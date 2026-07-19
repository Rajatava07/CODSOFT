import java.io.Serializable;

public class Student implements Serializable {
    // This ID ensures the class version matches when reading/writing to the file
    private static final long serialVersionUID = 1L; 

    private String name;
    private String rollNumber;
    private String grade;
    private String email; 

    // Constructor to initialize the student object
    public Student(String name, String rollNumber, String grade, String email) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.email = email;
    }

    // --- Getters and Setters ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Formats how the student data is displayed in the console
    @Override
    public String toString() {
        return String.format("Roll No: %-10s | Name: %-20s | Grade: %-5s | Email: %s", 
                              rollNumber, name, grade, email);
    }
}