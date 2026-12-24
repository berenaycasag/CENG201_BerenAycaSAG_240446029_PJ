package PART2;

// This class stores the information of a passenger's boarding request.
public class BoardingRequest {
    // Stores the ID of the passenger making the request.
    int passengerId;
    // Stores the flight number.
    String flightNumber;
    // Stores the time when the request was created.
    long requestTime;

    // Initializes a boarding request with passenger and flight information.
    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Returns the request details in a readable format.
    @Override
    public String toString() {
        return passengerId + " - " + flightNumber + " - " + requestTime;
    }
}