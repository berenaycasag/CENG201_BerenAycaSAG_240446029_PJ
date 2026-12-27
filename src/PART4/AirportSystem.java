package PART4;

// Combines the passenger list, boarding queue and boarding stack
// into one airport management system.
public class AirportSystem {
    // These objects manage passengers, boarding requests and completed records.
    private final PassengerList passengerList = new PassengerList();
    private final BoardingQueue boardingQueue = new BoardingQueue();
    private final BoardingStack boardingStack = new BoardingStack();

    // Adds a passenger to the passenger list.
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
    }

    // Adds a new boarding request to the queue.
    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    // Adds a completed boarding record to the stack.
    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    // Processes the first boarding request and creates a boarding record
    // if the passenger exists and the flight number matches.
    // binis istegini isleme.
    public void processBoardingRequest() {
        // Takes the first boarding request from the queue.
        BoardingRequest request = boardingQueue.dequeue();

        // Checks whether there is a request available for processing.
        if (request == null) {
            System.out.println("No boarding request available.");
            return;
        }

        // Finds the passenger using the ID in the request list.
        Passenger passenger = passengerList.findPassenger(request.passengerId);

        // Checks whether the passenger exists and belongs to the requested flight.
        if (passenger == null ||
                !passenger.flightNumber.equals(request.flightNumber)) {
            System.out.println("Passenger not found for request "
                    + request.passengerId);
            return;
        }

        //If everything is correct, we generate a boarding receipt from this slip.
        BoardingRecord record = new BoardingRecord(
                request.passengerId, request.flightNumber, request.requestTime);
        // Saves the completed boarding operation in the stack.
        boardingStack.push(record);

        System.out.println("Boarding processed: " + passenger.name);
    }

    //We assign a number to each of the terms "Economy", "Business", and "First".
    private int ticketRank(String ticketClass) {
        if (ticketClass.equalsIgnoreCase("Economy")) return 1;
        if (ticketClass.equalsIgnoreCase("Business")) return 2;
        if (ticketClass.equalsIgnoreCase("First")) return 3;
        return 4;
    }

    // Converts the passenger list into an array,
    // sorts it using Merge Sort and displays the result.
    public void mergeSortPassengers() {
        // Creates an array containing all passengers from the linked list.
        Passenger[] passengers = passengerList.toArray();
        mergeSort(passengers, 0, passengers.length - 1);

        System.out.println("\nPassengers Sorted by Ticket Class:");
        for (Passenger passenger : passengers) {
            System.out.println(passenger);
        }
    }

    // Starts the Merge Sort algorithm on the entire array.
    private void mergeSort(Passenger[] array, int left, int right) {
        // Divides the array into smaller parts until each part has one element.
        if (left < right) {
            // Finds the middle position to divide the array.
            int middle = left + (right - left) / 2;
            // Sorts the left half.
            mergeSort(array, left, middle);
            // Sorts the right half.
            mergeSort(array, middle + 1, right);
            // Combines the two sorted halves into one sorted section.
            merge(array, left, middle, right);
        }
    }

    // Merges two sorted parts of the array in the correct order.
    //birlestirme kismi
    private void merge(Passenger[] array, int left, int middle, int right) {
        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        // Creates temporary arrays to store the left and right parts.
        Passenger[] leftArray = new Passenger[leftSize];
        Passenger[] rightArray = new Passenger[rightSize];

        // Copies the left part into the temporary left array.
        for (int i = 0; i< leftSize; i++)
            leftArray[i] = array[ left + i ];
        // Copies the right part into the temporary right array
        for (int j = 0; j < rightSize; j++)
            rightArray[j] = array[middle + 1 + j];

        // i tracks the left array, j tracks the right array,
        // and k tracks the original array position.
        int i = 0, j = 0, k = left;

        // Compares ticket classes and places the smaller rank first.
        while (i < leftSize && j < rightSize) {
            if (ticketRank(leftArray[i].ticketClass)
                    <= ticketRank(rightArray[j].ticketClass)) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }
        }

        // Copies any remaining elements from the left array.
        while (i < leftSize) array[k++] = leftArray[i++];
        // Copies any remaining elements from the right array.
        while (j < rightSize) array[k++] = rightArray[j++];
    }

    // Displays the current state of all three data structures.
    public void printSystemState() {
        System.out.println("\n--- PASSENGER LIST ---");
        passengerList.printList();

        System.out.println("\n--- BOARDING QUEUE ---");
        boardingQueue.printQueue();
        System.out.println("Queue size: " + boardingQueue.size());

        System.out.println("\n--- BOARDING STACK ---");
        boardingStack.printStack();
    }
}
