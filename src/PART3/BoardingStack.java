package PART3;

public class BoardingStack {
    // Each node stores a boarding record and points to the next node.
    private static class Node {
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    // Top points to the most recently added record in the stack.
    private Node top;

    // Adds a new boarding record to the top of the stack.
    public void push(BoardingRecord record) {
        Node newNode = new Node(record);
        // Connects the new node to the previous top node.
        newNode.next = top;
        // Updates top to point to the newly added node.
        top = newNode;
    }

    // Removes and returns the most recently added record.
    public BoardingRecord pop() {
        // Returns null if the stack is empty.
        if (top == null) {
            return null;
        }

        BoardingRecord removed = top.data;
        // Moves top to the next node after removing the current top record.
        top = top.next;
        return removed;
    }

    // Returns the top record without removing it from the stack.
    public BoardingRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    // Displays all boarding records starting from the top.
    public void printStack() {
        if (top == null) {
            System.out.println("Boarding stack is empty.");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
