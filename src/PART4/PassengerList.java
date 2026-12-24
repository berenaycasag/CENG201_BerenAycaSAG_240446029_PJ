package PART4;

public class PassengerList {
    private static class Node {
        Passenger data;
        Node next;
        Node(Passenger data) { this.data = data; }
    }

    private Node head;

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

    public Passenger findPassenger(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.passengerId == id) return current.data;
            current = current.next;
        }
        return null;
    }

    public Passenger[] toArray() {
        int size = 0;
        Node current = head;
        while (current != null) {
            size++;
            current = current.next;
        }

        Passenger[] result = new Passenger[size];
        current = head;
        int index = 0;
        while (current != null) {
            result[index++] = current.data;
            current = current.next;
        }
        return result;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}