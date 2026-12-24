package PART4;

// Represents a passenger's request to board a flight.
public class BoardingRequest {
    // Stores the passenger ID, flight number and request time.
    int passengerId;
    String flightNumber;
    long requestTime;

    // Initializes a new boarding request.
    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Returns the request information as a String.
    @Override
    public String toString() {
        return passengerId + " - " + flightNumber + " - " + requestTime;
    }
}