package PART4;

public class BoardingQueue {
    private static class Node {
        BoardingRequest data;
        Node next;
        Node(BoardingRequest data) { this.data = data; }
    }

    private Node front;
    private Node rear;
    private int count;

    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    public BoardingRequest dequeue() {
        if (front == null) return null;

        BoardingRequest removed = front.data;
        front = front.next;
        if (front == null) rear = null;
        count--;
        return removed;
    }

    public int size() { return count; }

    public void printQueue() {
        Node current = front;
        if (current == null) {
            System.out.println("Boarding queue is empty.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
