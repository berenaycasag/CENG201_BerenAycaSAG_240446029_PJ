package PART1;

// This class stores the basic information of an airport passenger.
public class Passenger {
    // These variables store the passenger's ID, name, flight and ticket information.
    int passengerId;
    String name;
    String flightNumber;
    String ticketClass;
    int boardingGroup;

    // This constructor initializes a passenger with the given information.
    public Passenger(int passengerId, String name, String flightNumber,
                     String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // This method returns passenger information as a readable String.
    @Override
    public String toString() {
        return passengerId + " - " + name + " - " + flightNumber
                + " - " + ticketClass + " - Group " + boardingGroup;
    }
}
