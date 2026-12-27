package Task4;

import Task1.StudentList;
import Task1.Student;

import Task2.RegistrationRequest;
import Task2.RegistrationQueue;

import Task3.DropRecord;
import Task3.DropStack;

public class UniversitySystem {


    // The three data lists of our project.
    private StudentList studentList = new StudentList();
    private RegistrationQueue registrationQueue = new RegistrationQueue();
    private DropStack dropStack = new DropStack();


    //We add the data to the right list.
    public void addStudent(Student s) {
        studentList.addStudent(s); }

    public void addRegistrationRequest(RegistrationRequest r) {
        registrationQueue.enqueue(r); }

    public void addDropRecord(DropRecord d) {
        dropStack.push(d); }

    // process next student request
    public void processRegistrationRequest() {
        RegistrationRequest req = registrationQueue.dequeue();
        if (req == null) {
            return;
        }

        Student s = studentList.findStudent(req.getStudentId());
        if (s != null) {
            System.out.println("Processed for " + s.getName() + ":");
            req.printRequest();
        } else {
            System.out.println("Student not found (ID: " + req.getStudentId() + ")");
        }
    }
    // print methods for each part
    public void printStudents() {
        System.out.println("\n═════ Students ═════");
        studentList.printList();
    }

    public void printRegistrationQueue() {
        System.out.println("═════ Registration Queue (Size: " + registrationQueue.size() + ") ═════");
        registrationQueue.printQueue();
    }

    public void printDropStack() {
        System.out.println("═════ Drop Stack ═════");
        dropStack.printStack();
    }

    // print all of them
    public void printSystemState() {
        printStudents();
        printRegistrationQueue();
        printDropStack();
    }

    // sort students by GPA and print
    public void printSortedStudents() {
        studentList.bubbleSort();
        System.out.println("\n═════ Students Sorted by GPA ═════");
        studentList.printList();
    }
}