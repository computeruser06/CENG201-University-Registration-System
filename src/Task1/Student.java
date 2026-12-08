package Task1;

public class Student {


    // Student Informations

    private String name_surname;
    private String department;

    private int studentId;
    private int completedCredits;

    private double gpa;


    // Constructor

    public Student(String name_surname, String department, int studentId, int completedCredits, double gpa) {
        this.studentId = studentId;
        this.name_surname = name_surname;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits; }


    // Getter methods

    public String getName() {
        return name_surname; }

    public String getDepartment() {
        return department; }

    public int getStudentId() {
        return studentId; }

    public int getCompletedCredits() {
        return completedCredits; }

    public double getGpa() {
        return gpa; }


    // Method to display student details
    public void printStudent() {
        System.out.println("Name Surname: " + name_surname);
        System.out.println("Department: " + department);
        System.out.println("Student ID: " + studentId);
        System.out.println("GPA: " + gpa);
        System.out.println("Credits: " + completedCredits + "\n" );

    }
}
