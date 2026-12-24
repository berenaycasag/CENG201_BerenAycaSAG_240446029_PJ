package PART4;

public class BoardingRequest {
    int passengerId;
    String flightNumber;
    long requestTime;

    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    @Override
    public String toString() {
        return passengerId + " - " + flightNumber + " - " + requestTime;
    }
}