package PART2;

public class BoardingQueue {
    // Each node stores a boarding request and a reference to the next node.
    private class Node {
        BoardingRequest data;
        Node next;
        // Initializes boarding requests.
        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    // Front points to the first request in the queue.
    private Node front;
    // Rear points to the last request in the queue.
    private Node rear;
    // Keeps track of the number of requests.
    private int count;

    // Adds a new boarding request to the rear of the queue.
    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);

        // If the queue is empty, the new node becomes both front and rear.
        if (rear == null) {
            front = newNode;
            rear = newNode;
            // Otherwise, the new node is added after the current rear node.
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Removes and returns the first request from the queue.
    public BoardingRequest dequeue() {
        // Returns null when there are no requests to process.
        if (front == null) {
            return null;
        }

        BoardingRequest removed = front.data;
        // Moves front to the next node after removing the first request.
        front = front.next;

        if (front == null) {
            // Resets rear when the last request has been removed.
            rear = null;
        }
        count--;
        return removed;
    }

    // Returns the current number of requests in the queue.
    public int size() {
        return count;
    }

    // Displays all requests.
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