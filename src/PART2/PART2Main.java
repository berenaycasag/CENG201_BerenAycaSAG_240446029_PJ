package PART2;

public class PART2Main {
    public static void main(String[] args) {
        // Creates an empty boarding queue.
        BoardingQueue queue = new BoardingQueue();

        // Add eight boarding requests to demonstrate FIFO behavior.
        for (int id = 201; id <= 208; id++) {
            queue.enqueue(new BoardingRequest(id, "TK202", id * 1000L));
        }

        System.out.println("Initial queue size: " + queue.size());

        // Process three passengers from the front of the queue.
        for (int i = 0; i < 3; i++) {
            BoardingRequest request = queue.dequeue();
            System.out.println("Processed request: " + request);
        }

        // Print the remaining queue.
        System.out.println("\nRemaining Boarding Queue:");
        queue.printQueue();
        System.out.println("Remaining queue size: " + queue.size());
    }
}