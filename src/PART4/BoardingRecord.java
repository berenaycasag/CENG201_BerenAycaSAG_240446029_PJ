package PART4;

// Represents a completed boarding operation.
public class BoardingRecord {
    // Stores the passenger ID, flight number and operation time.
    int passengerId;
    String flightNumber;
    long requestTime;

    // Initializes a new boarding record.
    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Returns the boarding record details as a readable String.
    @Override
    public String toString() {
        return passengerId + " - " + flightNumber + " - " + requestTime;
    }
}
