package PART4;

// Creates the main airport management system.
public class PART4Main {
    public static void main(String[] args) {
        AirportSystem airport = new AirportSystem();

        // Add ten passengers.
        airport.addPassenger(new Passenger(101, "Defne", "TK101", "Business", 1));
        airport.addPassenger(new Passenger(102, "Lal", "TK101", "Economy", 3));
        airport.addPassenger(new Passenger(103, "Hatice", "TK101", "First", 1));
        airport.addPassenger(new Passenger(104, "Metin", "TK101", "Economy", 2));
        airport.addPassenger(new Passenger(105, "Kaan", "TK101", "Business", 2));
        airport.addPassenger(new Passenger(106, "Elif", "TK101", "First", 1));
        airport.addPassenger(new Passenger(107, "Ece", "TK101", "Economy", 3));
        airport.addPassenger(new Passenger(108, "Zeynep", "TK101", "Business", 2));
        airport.addPassenger(new Passenger(109, "Demir", "TK101", "Economy", 1));
        airport.addPassenger(new Passenger(110, "Buse", "TK101", "First", 1));

        // Add five boarding requests.
        for (int id = 101; id <= 105; id++) {
            airport.addBoardingRequest(
                    new BoardingRequest(id, "TK101", id * 1000L));
        }

        // Add two existing boarding records.
        airport.addBoardingRecord(new BoardingRecord(108, "TK101", 8000L));
        airport.addBoardingRecord(new BoardingRecord(109, "TK101", 9000L));

        // Process four boarding requests.
        System.out.println("--- PROCESSING BOARDING REQUESTS ---");
        for (int i = 0; i < 4; i++) {
            airport.processBoardingRequest();
        }

        // Display the final state and sort passengers.
        airport.printSystemState();
        airport.mergeSortPassengers();
    }
}
