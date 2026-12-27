package PART4;

// Creates the main airport management system.
public class PART4Main {
    public static void main(String[] args) {
        AirportSystem airport = new AirportSystem();

        // Add ten passengers.
        airport.addPassenger(new Passenger(101, "Defne Lal ATAK", "TK101", "Business", 1));
        airport.addPassenger(new Passenger(102, "Nehir CALISKAN", "TK101", "Economy", 3));
        airport.addPassenger(new Passenger(103, "Hatice ALPASLAN", "TK101", "First", 1));
        airport.addPassenger(new Passenger(104, "Metin DEMIR", "TK101", "Economy", 2));
        airport.addPassenger(new Passenger(105, "Kaan BAYDEMIR", "TK101", "Business", 2));
        airport.addPassenger(new Passenger(106, "Elif AKYOL", "TK101", "First", 1));
        airport.addPassenger(new Passenger(107, "Ece SUNGU", "TK101", "Economy", 3));
        airport.addPassenger(new Passenger(108, "Sena SARI", "TK101", "Business", 2));
        airport.addPassenger(new Passenger(109, "Lidya PINAR ", "TK101", "Economy", 1));
        airport.addPassenger(new Passenger(110, "Ceren ZAFER", "TK101", "First", 1));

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

        // Display the final state.
        airport.printSystemState();
        // Sort passengers.
        airport.mergeSortPassengers();
    }
}
