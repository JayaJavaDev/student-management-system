// 1. Private instance variables
class Student {
    private int studentId;
    private String studentName;
    private int age;
    private String course;

// 2. Default Constructor
    Student() {
        this.studentId = 0;
        this.studentName = "Unknown";
        this.age = 0;
        this.course = "Not Assigned";
    }

// 3. Parameterized Constructor
    Student(int studentId, String studentName, int age, String course) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.course = course;
    }

// 4. Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

// 5. Setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

// 6. Display Method
    public void displayDetails() {
        System.out.println("Student ID: " + getStudentId());
        System.out.println("Name: " + getStudentName());
        System.out.println("Age: " + getAge());
        System.out.println("Course: " + getCourse());
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        // Student 1 - Default Constructor
        Student student1 = new Student();

        student1.setStudentId(101);
        student1.setStudentName("Arun");
        student1.setAge(22);
        student1.setCourse("Java Full Stack");

        System.out.println("===== Student 1 =====");
        student1.displayDetails();

        System.out.println();

        // Student 2 - Parameterized Constructor
        Student student2 = new Student(102, "Priya", 24, "Python Full Stack");

        System.out.println("===== Student 2 =====");
        student2.displayDetails();
    }
}
