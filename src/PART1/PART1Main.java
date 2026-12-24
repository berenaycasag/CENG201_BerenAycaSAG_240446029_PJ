package PART1;

public class PART1Main {
    public static void main(String[] args) {
        PassengerList passengers = new PassengerList();

        // Add five passengers.
        passengers.addPassenger(new Passenger(101, "Beren", "TK101", "Business", 1));
        passengers.addPassenger(new Passenger(102, "Ece", "TK101", "Economy", 2));
        passengers.addPassenger(new Passenger(103, "Zeynep", "TK101", "First", 1));
        passengers.addPassenger(new Passenger(104, "Dilara", "TK101", "Economy", 3));
        passengers.addPassenger(new Passenger(105, "Nur", "TK101", "Business", 2));

        // Remove one passenger by ID.
        passengers.removePassenger(103);

        // Search for a passenger.
        Passenger result = passengers.findPassenger(104);
        if (result != null) {
            System.out.println("Passenger found: " + result);
        } else {
            System.out.println("Passenger not found.");
        }

        // Print the final list.
        System.out.println("\nFinal Passenger List:");
        passengers.printList();
    }
}