package PART4;

public class BoardingStack {
    private static class Node {
        BoardingRecord data;
        Node next;
        Node(BoardingRecord data) { this.data = data; }
    }

    private Node top;

    public void push(BoardingRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    public BoardingRecord pop() {
        if (top == null) return null;
        BoardingRecord removed = top.data;
        top = top.next;
        return removed;
    }

    public BoardingRecord peek() {
        return top == null ? null : top.data;
    }

    public void printStack() {
        Node current = top;
        if (current == null) {
            System.out.println("Boarding stack is empty.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
