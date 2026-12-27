package Task1;

public class StudentList {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head = null; // start of the list

    public void addStudent(Student student) {
        Node newNode = new Node(student);  // Add a new student to the end of the list

        if (head == null) {
            head = newNode;   // If list is empty, new node becomes head
        } else {
            Node temp = head;     // Go to the last node
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Removes a student by their ID
    public void removeStudent(int id) {
        if (head == null) {     // Case 1: Empty List.
            System.out.println("List is already empty.");
            return; }

        if (head.data.getStudentId() == id) {    // Case 2: The student to remove is at the head
            String deletedName = head.data.getName(); // keep the name for print the student name
            head = head.next;
            System.out.println("Student with ID " + id + " removed. " + (deletedName));
            return; }

        Node temp = head;
        while (temp.next != null) {
            if(temp.next.data.getStudentId() == id) {  // Case 3: Search for the student in the rest of the list
            temp.next = temp.next.next;
            System.out.println("Student deleted: " + id);
            return; }

            temp = temp.next;
        }

        System.out.println("Student not found: " + id );
}


    // Search student by ID
    public Student findStudent(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.getStudentId() == id) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null; // Not found
    }

    // Print all students
    public void printList() {
        if (head == null) {
            System.out.println("There is no student in the list.");
            return;
        }

        Node temp = head;
        while (temp != null) {
            temp.data.printStudent();
            temp = temp.next;
        }
    }

    //Using Bubble Sort students by GPA
    public void bubbleSort() {
        if (head == null) {
            return;
        }

        Node current= head;
        while (current !=null) {
            Node nextNode = head;

            while (nextNode.next != null) {
                //We compare side by side students by GPA (high to low)
                if (nextNode.data.getGpa() < nextNode.next.data.getGpa()) {
                    //Then swap the student references
                    Student temp = nextNode.data;
                    nextNode.data = nextNode.next.data;
                    nextNode.next.data = temp;
                }
                nextNode = nextNode.next;
            }

            //We move to the next student
            current = current.next;
        }
    }
}