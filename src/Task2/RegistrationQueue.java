package Task2;

public class RegistrationQueue {

    public class Node {
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    //front and back of the queue
    private Node head = null;
    private Node tail = null;

    // add request to the end
    public void enqueue(RegistrationRequest r) {
        Node newNode = new Node(r);

        if (head == null) {  // if queue is empty
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode; // link to last node
            tail = newNode;
        }
    }


    // remove and return first request
    public RegistrationRequest dequeue() {
        if (head == null) {
            System.out.println("Queue is empty.");
            return null; }


        RegistrationRequest temp = head.data; // keep data to return
        head = head.next;


        if (head == null) { // if queue is empty now
        tail = null; }


        return temp;
    }

    // count requests in queue
    public int size() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }


    // print all requests
    public void printQueue() {
        if (head == null) {
            System.out.println("There is no request in the queue.");
            return;
        }

        Node temp = head;
        while (temp != null) {
            temp.data.printRequest();
            temp = temp.next;
        }
    }
}