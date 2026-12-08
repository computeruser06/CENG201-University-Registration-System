package Task2;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n⫘⫘⫘⫘⫘⫘ TASK 2: COURSE REGISTRATION QUEUE TEST ⫘⫘⫘⫘⫘⫘");

        RegistrationQueue queue = new RegistrationQueue();

        //Add 8 registration requests
        queue.enqueue(new RegistrationRequest("CENG201", 101, 1001));
        queue.enqueue(new RegistrationRequest("CHEM101", 102, 1002));
        queue.enqueue(new RegistrationRequest("MATH201", 103, 1003));
        queue.enqueue(new RegistrationRequest("SENG211", 104, 1004));
        queue.enqueue(new RegistrationRequest("CENG201", 105, 1005));
        queue.enqueue(new RegistrationRequest("CHEM101", 106, 1006));
        queue.enqueue(new RegistrationRequest("SENG102", 107, 1007));
        queue.enqueue(new RegistrationRequest("CHEM101", 108, 1008));


        System.out.println("\n═══════ Initial Queue (Size: " + queue.size() + ") ═══════");
        queue.printQueue();


        //Process (dequeue) 3 requests
        System.out.println("\n═══════ Processing 3 Requests ═══════");
        RegistrationRequest request1 = queue.dequeue();
        if (request1 != null) {
            System.out.println("Processed:");
            request1.printRequest();
        }

        RegistrationRequest request2 = queue.dequeue();
        if (request2 != null) {
            System.out.println("Processed:");
            request2.printRequest();
        }

        RegistrationRequest request3 = queue.dequeue();
        if (request3 != null) {
            System.out.println("Processed:");
            request3.printRequest();
        }

        //Print the remaining queue
        System.out.println("\n═══════ Remaining Queue (Size: " + queue.size() + ") ═══════");
        queue.printQueue();
    }
}