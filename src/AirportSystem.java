/**
 * Your Name:        İrem Yılmaz
 * Your Student ID:  240444011
 */

public class AirportSystem {

    //It stores all reqistered passengers
    private PassengerList passengerList;
    //The oldest request is processed first - FIFO
    private BoardingQueue boardingQueue;
    //The most recent one is on top - LIFO
    private BoardingStack boardingStack;

    //It creates an airport system with empty data structures
    public AirportSystem() {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
    }

    //It adds a passenger to the end of the passenger list
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
        System.out.println("Added passenger: " + passenger);
    }

    //It adds a boarding request to the end of the queue

    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
        System.out.println("Added request: " + request);
    }

    //It pushes a boarding record onto the top of the stack
    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
        System.out.println("Added record: " + record);
    }

    //It takes the next request from the queue and processed it:
    //1. It removes the request at the front of the queue
    //2. It looks for the passenger with thw same ID int the passenger list
    //3. If the passenger exists, It creates a boarding record and push it onto the stack
    public void processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();

        //If the queue was empty, there is nothing to process
        if (request == null) {
            return;
        }

        Passenger found = passengerList.findPassenger(request.getPassengerID());

        if (found != null) {

            //The record uses the current time as the boarding time
            BoardingRecord record = new BoardingRecord(request.getPassengerID(), request.getFlightNumber(), System.currentTimeMillis());
            addBoardingRecord(record);
            System.out.println("Processed: " + found);
        } else {
            //The request has already been removed from the queue
            System.out.println("Passenger not found!");
        }
    }

    //It prints all passengers in the list
    public void printPassengers() {
        System.out.println("\n=== Passengers ===");
        passengerList.printList();
    }

    //It prints all waiting requests from front to rear
    public void printQueue() {
        System.out.println("\n=== Queue ===");
        boardingQueue.printQueue();
    }

    //It prints all boarding records from top to bottom
    public void printStack() {
        System.out.println("\n=== Stack ===");
        boardingStack.printStack();
    }

    //It sorts the passenger list by ticket class
    public void sortPassengersByTicketClass() {
        passengerList.sortByTicketClass();
    }

    //It prints the passenger list, the stack and the queue together
    public void printSystemState() {
        printPassengers();
        printQueue();
        printStack();
    }
}
