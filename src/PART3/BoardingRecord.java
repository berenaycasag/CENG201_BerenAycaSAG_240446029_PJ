package PART3;

// This class stores information about a completed boarding record.
public class BoardingRecord {
    int passengerId;
    String flightNumber;
    // Stores the request timestamp.
    long requestTime;

    // Initializes a boarding record with the given information.
    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Converts the boarding record information into a readable String.
    @Override
    public String toString() {
        return passengerId + " - " + flightNumber + " - " + requestTime;
    }
}