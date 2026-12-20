package Task3;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n⫘⫘⫘⫘⫘⫘ TASK 3: COURSE DROP STACK TEST ⫘⫘⫘⫘⫘⫘");

        DropStack stack = new DropStack();

        // Add 5 course drop records
        stack.push(new DropRecord("CENG201", 101, 2001));
        stack.push(new DropRecord("CHEM101", 102, 2002));
        stack.push(new DropRecord("MATH201", 103, 2003));
        stack.push(new DropRecord("SENG211", 104, 2004));
        stack.push(new DropRecord("SENG102", 105, 2005));

        System.out.println("\n═══════ Initial Drop Stack ═══════");
        stack.printStack();

        // Check top record with peek
        System.out.println("\n═══════ Most Recent Drop (Peek) ═══════");
        DropRecord topRecord = stack.peek();
        if (topRecord != null) {
            topRecord.printRecord();
        }

        // Process pop 2 records
        System.out.println("\n═══════ Processing 2 Drop Records (Pop) ═══════");
        DropRecord record1 = stack.pop();
        if (record1 != null) {
            System.out.println("Processed:");
            record1.printRecord();
        }

        DropRecord record2 = stack.pop();
        if (record2 != null) {
            System.out.println("Processed:");
            record2.printRecord();
        }

        // Print the remaining stack
        System.out.println("\n═══════ Remaining Drop Stack ═══════");
        stack.printStack();
    }
}