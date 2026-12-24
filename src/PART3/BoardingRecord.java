package PART3;

public class BoardingRecord {
    int passengerId;
    String flightNumber;
    long requestTime;

    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    @Override
    public String toString() {
        return passengerId + " - " + flightNumber + " - " + requestTime;
    }
}