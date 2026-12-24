package PART1;

public class Passenger {
    int passengerId;
    String name;
    String flightNumber;
    String ticketClass;
    int boardingGroup;

    public Passenger(int passengerId, String name, String flightNumber,
                     String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    @Override
    public String toString() {
        return passengerId + " - " + name + " - " + flightNumber
                + " - " + ticketClass + " - Group " + boardingGroup;
    }
}
