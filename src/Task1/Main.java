package Task1;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n⫘⫘⫘⫘⫘⫘ TASK 1: STUDENT LINKED LIST TEST ⫘⫘⫘⫘⫘⫘");

        StudentList list = new StudentList();

        // 1. Add some students to the list
        list.addStudent(new Student("Alperen Sari", "Computer Engineering", 101, 45, 3.20));
        list.addStudent(new Student("Sevket Tarhan", "Industrial Engineering", 102, 60, 3.65));
        list.addStudent(new Student("Batuhan Bolukbasi", "Computer Engineering", 103, 30, 2.80));
        list.addStudent(new Student("Huseyin Dincer", "English Teacher", 104, 75, 3.90));
        list.addStudent(new Student("Alper Gümüs", "Management Information Systems", 105, 50, 3.10));

        System.out.println("\n═══════ Initial Student List ═══════");
        list.printList();

        // 2. Remove one student by ID
        System.out.println("\n═══════ Removing Student with ID 103 ═══════");
        list.removeStudent(103);

        // 3. Search for one student by ID
        System.out.println("\n═══════ Searching for Student with ID 104 ═══════");
        Student found = list.findStudent(104);
        if (found != null) {
            System.out.println("Student found: ⤵⤵⤵ ");
            found.printStudent();
        } else {
            System.out.println("Student not found.");
        }

        // 4. Print the final list
        System.out.println("\n═══════ Final Student List ═══════");
        list.printList();
    }
}