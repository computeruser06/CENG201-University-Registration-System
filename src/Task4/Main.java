package Task4;

import Task1.Student;
import Task2.RegistrationRequest;
import Task3.DropRecord;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n⫘⫘⫘⫘⫘⫘ TASK 4: UNIVERSITY REGISTRATION SYSTEM ⫘⫘⫘⫘⫘⫘");

        UniversitySystem system = new UniversitySystem();

        //Add 10 students
        system.addStudent(new Student("Alperen Sari", "Computer Engineering", 101, 45, 3.20));
        system.addStudent(new Student("Sevket Tarhan", "Industrial Engineering", 102, 60, 3.65));
        system.addStudent(new Student("Batuhan Bolukbasi", "Computer Engineering", 103, 30, 2.80));
        system.addStudent(new Student("Huseyin Dincer", "English Teacher", 104, 75, 3.90));
        system.addStudent(new Student("Alper Gumus", "Management Information Systems", 105, 50, 3.10));
        system.addStudent(new Student("Kerim Cay", "Software Engineering", 106, 42, 2.64));
        system.addStudent(new Student("Atila Gozen", "Software Engineering", 107, 58, 3.42));
        system.addStudent(new Student("Ege Keskin", "Electrical Engineering", 108, 71, 3.83));
        system.addStudent(new Student("Yigit Durgun", "Electrical Engineering", 109, 34, 2.91));
        system.addStudent(new Student("Eyup Gulgonul", "Computer Engineering", 110, 63, 3.54));


        //Add 5 registration requests
        system.addRegistrationRequest(new RegistrationRequest("CENG201", 101, 1001));
        system.addRegistrationRequest(new RegistrationRequest("SENG211", 103, 1002));
        system.addRegistrationRequest(new RegistrationRequest("MATH201", 106, 1003));
        system.addRegistrationRequest(new RegistrationRequest("CHEM101", 108, 1004));
        system.addRegistrationRequest(new RegistrationRequest("SENG102", 110, 1005));

        //Add 2 coursedrop records
        system.addDropRecord(new DropRecord("MATH201", 103, 2001));
        system.addDropRecord(new DropRecord("CHEM101", 105, 2002));

        //Process 4 registration requests
        System.out.println("\n═══════ Processing 4 Requests ═══════");
        system.processRegistrationRequest();
        system.processRegistrationRequest();
        system.processRegistrationRequest();
        system.processRegistrationRequest();

        //Print final system state
        System.out.println("\n═══════ Final System State ═══════");
        system.printSystemState();

        //Sort and print students by GPA
        System.out.println("\n═══════ Sorted Students by GPA ═══════");
        system.printSortedStudents();
    }
}