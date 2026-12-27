package PART4;

// Implements a custom queue using linked list nodes.
public class BoardingQueue {
    // Represents a node.
    private static class Node {
        // Stores the boarding request.
        BoardingRequest data;
        Node next;
        Node(BoardingRequest data) { this.data = data; }
    }

    // Points to the first request in the queue.
    private Node front;
    // Points to the last request.
    private Node rear;
    // Stores the number of requests.
    private int count;

    // Adds a new boarding request to the rear of the queue.
    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);
        // Checks whether the queue is empty.
        if (rear == null) {
            front = rear = newNode;
        // Adds the new node after the current rear node.
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        // Increases the number of requests by one.
        count++;
    }

    // Removes and returns the first request.
    public BoardingRequest dequeue() {
        // Checks whether the queue is empty.
        if (front == null) return null;

        // Saves the first request before removing it.
        BoardingRequest removed = front.data;
        // Moves the front pointer to the next node.
        front = front.next;
        // Resets rear if the queue becomes empty.
        if (front == null) rear = null;
        // Decreases the number of requests by one.
        count--;
        // Returns the removed request.
        return removed;
    }

    // Returns the total number of requests.
    public int size() { return count; }

    // Prints all requests currently in the queue.
    public void printQueue() {
        // Starts traversing the queue from the front node.
        Node current = front;
        if (current == null) {
            System.out.println("Boarding queue is empty.");
            return;
        }
        // Continues until all nodes have been visited.
        while (current != null) {
            System.out.println(current.data);

            current = current.next;
        }
    }
}
