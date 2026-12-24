package PART4;

// Implements a custom stack using linked list nodes.
public class BoardingStack {
    // Represents a node in the linked list.
    private static class Node {
        // Stores the boarding record.
        BoardingRecord data;
        // Points to the next node in the stack.
        Node next;
        Node(BoardingRecord data) { this.data = data; }
    }

    // Points to the most recently added record.
    private Node top;

    // Adds a new boarding record to the top of the stack.
    public void push(BoardingRecord record) {
        // Creates a new node containing the boarding record.
        Node newNode = new Node(record);
        // Connects the new node to the previous top node.
        newNode.next = top;
        // Updates top to point to the new node.
        top = newNode;
    }

    // Removes and returns the top record from the stack.
    public BoardingRecord pop() {
        // Checks whether the stack is empty.
        if (top == null) return null;
        // Saves the top record before removing it.
        BoardingRecord removed = top.data;
        // Moves top to the next node.
        top = top.next;
        // Returns the removed record.
        return removed;
    }

    // Returns the top record without removing it.
    public BoardingRecord peek() {
        return top == null ? null : top.data;
    }

    // Prints all boarding records starting from the top.
    public void printStack() {
        // Starts traversing the stack from the top node.
        Node current = top;
        if (current == null) {
            System.out.println("Boarding stack is empty.");
            return;
        }
        // Continues until all nodes have been visited.
        while (current != null) {
            System.out.println(current.data);
            // Moves to the next node.
            current = current.next;
        }
    }
}
