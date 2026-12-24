package PART2;

public class BoardingQueue {
    private class Node {
        BoardingRequest data;
        Node next;

        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    public BoardingRequest dequeue() {
        if (front == null) {
            return null;
        }

        BoardingRequest removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        count--;
        return removed;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        if (front == null) {
            System.out.println("Boarding queue is empty.");
            return;
        }

        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}