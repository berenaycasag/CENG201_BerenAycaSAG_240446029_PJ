package PART3;

public class BoardingStack {
    private static class Node {
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public void push(BoardingRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    public BoardingRecord pop() {
        if (top == null) {
            return null;
        }

        BoardingRecord removed = top.data;
        top = top.next;
        return removed;
    }

    public BoardingRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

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
