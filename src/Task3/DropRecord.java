package Task3;

public class DropRecord {

    private String courseCode;
    private int studentId;
    private long dropTime;

    // It gives values for the new record.
    public DropRecord(String courseCode, int studentId, long dropTime) {
        this.courseCode = courseCode;
        this.studentId = studentId;
        this.dropTime = dropTime;
    }

    // Getter methods
    public String getCourseCode() {
        return courseCode; }

    public int getStudentId() {
        return studentId; }

    public long getDropTime() {
        return dropTime; }

    // Method to display drop record details
    public void printRecord() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Student ID: " + studentId);
        System.out.println("Drop Time: " + dropTime + "\n");

    }
}
