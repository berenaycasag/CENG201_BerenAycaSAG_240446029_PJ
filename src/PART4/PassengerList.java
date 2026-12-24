package PART4;

// Manages registered passengers using a custom singly linked list.
public class PassengerList {
    // A node stores a passenger and a reference to the next node.
    private static class Node {
        Passenger data;
        Node next;
        Node(Passenger data) { this.data = data; }
    }

    // Points to the first passenger in the linked list.
    private Node head;

    // Adds a new passenger to the end of the passenger list.
    public void addPassenger(Passenger passenger) {
        Node newNode = new Node(passenger);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) current = current.next;
        current.next = newNode;
    }

    // Searches for a passenger using the passenger ID.
    public Passenger findPassenger(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.passengerId == id) return current.data;
            current = current.next;
        }
        return null;
    }

    // Copies the passengers from the linked list into an array.
    public Passenger[] toArray() {
        int size = 0;
        Node current = head;
        // Counts the total number of passengers in the list.
        while (current != null) {
            size++;
            current = current.next;
        }

        Passenger[] result = new Passenger[size];
        current = head;
        int index = 0;
        // Copies each passenger into the array.
        while (current != null) {
            result[index++] = current.data;
            current = current.next;
        }
        return result;
    }

    // Prints all passengers currently stored in the linked list.
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}