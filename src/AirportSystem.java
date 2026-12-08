public class AirportSystem {

    //It stores all registered passengers
    private PassengerList passengerList;
    //It is the waiting boarding requests 
    private BoardingQueue boardingQueue;
    //It is the history of completed boardings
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

    public void processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();
        if (request == null) {
            return;
        }

        Passenger found = passengerList.findPassenger(request.getPassengerID());

        if (found != null) {
            BoardingRecord record = new BoardingRecord(request.getPassengerID(), request.getFlightNumber(), System.currentTimeMillis());
            addBoardingRecord(record);
            System.out.println("Processed: " + found);
        } else {
            System.out.println("Passenger not found!");
        }
    }

    public void printPassengers() {
        System.out.println("\n=== Passengers ===");
        passengerList.printList();
    }

    public void printQueue() {
        System.out.println("\n=== Queue ===");
        boardingQueue.printQueue();
    }

    public void printStack() {
        System.out.println("\n=== Stack ===");
        boardingStack.printStack();
    }

    public void sortPassengersByTicketClass() {
        passengerList.sortByTicketClass();
    }

    public void printSystemState() {
        printPassengers();
        printQueue();
        printStack();
    }
}
