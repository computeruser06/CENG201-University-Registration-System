package Task3;

public class DropStack {

    class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data =data;
            this.next =null;
        }
    }

    private Node top = null; // stack top

    // add new record to top
    public void push(DropRecord r) {
        Node newNode = new Node(r);
        if (top == null) { // if stack is empty
            top = newNode;
        } else {
            newNode.next = top; // put new node on top
            top = newNode; }
    }

    //remove and return top record
    public DropRecord pop() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        DropRecord temp = top.data; // Save the data to be restored
        top = top.next;
        return temp;
    }

    //show top record without removing
    public DropRecord peek() {
        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }
        return top.data;
    }

    //print all records
    public void printStack() {
        if (top == null) {
            System.out.println("There is no drop record in the stack.");
            return;
        }

        Node temp = top;
        while (temp != null) {
            temp.data.printRecord();
            temp = temp.next;
        }
    }
}