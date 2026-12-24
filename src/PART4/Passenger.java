package PART4;

// Represents a passenger registered in the airport system.
public class Passenger {
    // Stores the passenger's personal and flight information.
    int passengerId;
    String name;
    String flightNumber;
    String ticketClass;
    int boardingGroup;

    // Initializes the passenger object with the given values.
    public Passenger(int passengerId, String name, String flightNumber,
                     String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // Returns all passenger details as a readable String.
    @Override
    public String toString() {
        return passengerId + " - " + name + " - " + flightNumber
                + " - " + ticketClass + " - Group " + boardingGroup;
    }
}