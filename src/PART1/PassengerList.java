package PART1;

public class PassengerList {
    // Each node stores one passenger and a reference to the next node.
    private class Node {
        // Stores the passenger information.
        Passenger data;
        // Points to the next node in the list.
        Node next;

        // Creates a new node and initializes its next reference as null.
        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    // Head points to the first node of the linked list.
    private Node head;

    // Adds a new passenger to the end of the linked list.
    public void addPassenger(Passenger passenger) {
        Node newNode = new Node(passenger);

        // If the list is empty, the new node becomes the first node.
        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        // Moves through the list until the last node is reached.
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Searches for a passenger by ID and removes the matching node.
    public void removePassenger(int id) {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }

        // If the passenger is in the first node, head moves to the next node.
        if (head.data.passengerId == id) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.passengerId == id) {
                // Connects the previous node to the node after the removed passenger.
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }

        System.out.println("Passenger " + id + " was not found.");
    }

    // Searches the linked list and returns the passenger with the given ID.
    public Passenger findPassenger(int id) {
        Node current = head;

        while (current != null) {
            if (current.data.passengerId == id) {
                return current.data;
            }
            current = current.next;
        }
        // Returns null if no passenger with the given ID exists.
        return null;
    }

    // Displays all passengers by traversing the linked list.
    public void printList() {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}