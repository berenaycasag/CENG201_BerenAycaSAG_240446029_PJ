package PART1;

public class PassengerList {
    private class Node {
        Passenger data;
        Node next;

        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public void addPassenger(Passenger passenger) {
        Node newNode = new Node(passenger);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void removePassenger(int id) {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }

        if (head.data.passengerId == id) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.passengerId == id) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }

        System.out.println("Passenger " + id + " was not found.");
    }

    public Passenger findPassenger(int id) {
        Node current = head;

        while (current != null) {
            if (current.data.passengerId == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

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