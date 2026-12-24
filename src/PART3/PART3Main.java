package PART3;

public class PART3Main {
    public static void main(String[] args) {
        // Creates an empty boarding stack.
        BoardingStack stack = new BoardingStack();

        // Add five boarding records.
        for (int id = 301; id <= 305; id++) {
            stack.push(new BoardingRecord(id, "TK303", id * 1000L));
        }

        System.out.println("Most recent record: " + stack.peek());

        // Remove two records from the top of the stack.
        for (int i = 0; i < 2; i++) {
            System.out.println("Removed record: " + stack.pop());
        }

        // Print the remaining stack.
        System.out.println("\nRemaining Boarding Stack:");
        stack.printStack();
    }
}