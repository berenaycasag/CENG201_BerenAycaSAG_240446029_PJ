package PART4;

public class AirportSystem {
    private final PassengerList passengerList = new PassengerList();
    private final BoardingQueue boardingQueue = new BoardingQueue();
    private final BoardingStack boardingStack = new BoardingStack();

    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
    }

    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    public void processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();

        if (request == null) {
            System.out.println("No boarding request available.");
            return;
        }

        Passenger passenger = passengerList.findPassenger(request.passengerId);

        if (passenger == null ||
                !passenger.flightNumber.equals(request.flightNumber)) {
            System.out.println("Passenger not found for request "
                    + request.passengerId);
            return;
        }

        BoardingRecord record = new BoardingRecord(
                request.passengerId, request.flightNumber, request.requestTime);
        boardingStack.push(record);

        System.out.println("Boarding processed: " + passenger.name);
    }

    private int ticketRank(String ticketClass) {
        if (ticketClass.equalsIgnoreCase("Economy")) return 1;
        if (ticketClass.equalsIgnoreCase("Business")) return 2;
        if (ticketClass.equalsIgnoreCase("First")) return 3;
        return 4;
    }

    public void mergeSortPassengers() {
        Passenger[] passengers = passengerList.toArray();
        mergeSort(passengers, 0, passengers.length - 1);

        System.out.println("\nPassengers Sorted by Ticket Class:");
        for (Passenger passenger : passengers) {
            System.out.println(passenger);
        }
    }

    private void mergeSort(Passenger[] array, int left, int right) {
        if (left < right) {
            int middle = left + (right - left) / 2;
            mergeSort(array, left, middle);
            mergeSort(array, middle + 1, right);
            merge(array, left, middle, right);
        }
    }

    private void merge(Passenger[] array, int left, int middle, int right) {
        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        Passenger[] leftArray = new Passenger[leftSize];
        Passenger[] rightArray = new Passenger[rightSize];

        for (int i = 0; i< leftSize; i++)
            leftArray[i] = array[ middle + 1 + i];

        for (int j = 0; j < rightSize; j++)
            rightArray[j] = array[middle + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < leftSize && j < rightSize) {
            if (ticketRank(leftArray[i].ticketClass)
                    <= ticketRank(rightArray[j].ticketClass)) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }
        }

        while (i < leftSize) array[k++] = leftArray[i++];
        while (j < rightSize) array[k++] = rightArray[j++];
    }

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
