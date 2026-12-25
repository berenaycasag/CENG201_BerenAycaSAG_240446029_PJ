package PART1;

public class PART1Main {
    public static void main(String[] args) {
        // Creates an empty passenger list.
        PassengerList passengers = new PassengerList();

        // Add five passengers.
        passengers.addPassenger(new Passenger(101, "Beren Ayça SAĞ", "TK101", "Business", 1));
        passengers.addPassenger(new Passenger(102, "Nehir Ece ALKAN", "TK101", "Economy", 2));
        passengers.addPassenger(new Passenger(103, "Zeynep DEMIRKAPU", "TK101", "First", 1));
        passengers.addPassenger(new Passenger(104, "Dilara ALTINAY", "TK101", "Economy", 3));
        passengers.addPassenger(new Passenger(105, "Ipek Nur KARA", "TK101", "Business", 2));

        // Remove one passenger by ID is 103.
        passengers.removePassenger(103);

        // Search for a passenger with ID 104.
        Passenger result = passengers.findPassenger(104);
        // Checks whether the passenger was found.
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