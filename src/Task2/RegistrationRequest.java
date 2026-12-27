package Task2;

public class RegistrationRequest {


    private String courseCode;
    private int studentId;
    private long requestTime;


    //It gives value for the new request.
    public RegistrationRequest(String courseCode, int studentId, long requestTime) {
        this.courseCode = courseCode;
        this.studentId = studentId;
        this.requestTime = requestTime;
    }


    // Getter methods

    public String getCourseCode() {
    return courseCode; }

    public int getStudentId () {
        return studentId; }

    public long getRequestTime () {
        return requestTime; }


    // Method to display request details
    public void printRequest () {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Student ID: " + studentId);
        System.out.println("Request Time: " + requestTime + "\n");

    }
}

