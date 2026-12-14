/**
 * Your Name:        İrem Yılmaz
 * Your Student ID:  240444011
 *
 * Tests all parts of the airport system:
 * Task 1: Passenger list
 * Task 2: Boarding queue
 * Task 3: Boarding stack
 * Task 4: Airport system (sorting included)
 */


public class TestScenario {
    public static void main (String[] args) {
        PassengerList passengerList = new PassengerList();
        Passenger p1 = new Passenger(101, "İrem Yılmaz", "TK419", "First", 2);
        passengerList.addPassenger(p1);
        Passenger p2 = new Passenger(158, "Hatice Sena Açıkgöz", "TK58", "Business", 1);
        passengerList.addPassenger(p2);
        Passenger p3 = new Passenger(216, "Furkan Kaan Alkan", "TK90", "Economy", 3);
        passengerList.addPassenger(p3);
        Passenger p4 = new Passenger(161, "Buğse Sena Aydın", "TK1343", "Business", 2);
        passengerList.addPassenger(p4);
        Passenger p5 = new Passenger(312, "Mert Karagöz", "TK1323", "First", 1);
        passengerList.addPassenger(p5);

        System.out.println("\n===== TASK 1: PASSENGER LIST =====");

        System.out.println("\n=== Initial List ===");
        passengerList.printList();

        System.out.println("\n=== Removing Passenger 216 ===");
        passengerList.removePassenger(216);

        System.out.println("\n=== Searching passenger 101 ===");
        Passenger found = passengerList.findPassenger(101);
        if (found != null) {
            System.out.println("Found: " + found);
        }
        else {
            System.out.println("Passenger not found.");
        }

        System.out.println("\n=== Final List ===");
        passengerList.printList();

        System.out.println("\n===== TASK 2: BOARDING QUEUE =====");

        BoardingQueue queue = new BoardingQueue();

        queue.enqueue(new BoardingRequest(181, "TK2505", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(183, "TK1881", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(216, "TK53  ", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(312, "TK589 ", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(456, "TK102 ", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(104, "TK25  ", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(343, "TK489 ", System.currentTimeMillis()));
        queue.enqueue(new BoardingRequest(107, "TK90  ", System.currentTimeMillis()));

        System.out.println("\n=== Initial Queue ===");

        queue.printQueue();

        System.out.println("\nQueue size: " + queue.size());

        System.out.println("\n=== Dequeue 3 passengers ===");

        BoardingRequest processed = queue.dequeue();

        System.out.println("Processing: " + processed);

        processed = queue.dequeue();

        System.out.println("Processing: " + processed);

        processed = queue.dequeue();

        System.out.println("Processing: " + processed);

        System.out.println("\n=== Remaining Queue ===");

        queue.printQueue();

        System.out.println("\nQueue size: " + queue.size());

        System.out.println("\n===== TASK 3: BOARDING STACK =====");

        BoardingStack stack = new BoardingStack();

        stack.push(new BoardingRecord(201, "TK100", System.currentTimeMillis()));
        stack.push(new BoardingRecord(202, "TK101", System.currentTimeMillis()));
        stack.push(new BoardingRecord(203, "TK102", System.currentTimeMillis()));
        stack.push(new BoardingRecord(204, "TK103", System.currentTimeMillis()));
        stack.push(new BoardingRecord(205, "TK104", System.currentTimeMillis()));

        System.out.println("\n=== Initial Stack ===");

        stack.printStack();

        System.out.println("Stack size: " + stack.size());

        System.out.println("\n=== Peek ===");

        System.out.println("Top record: " + stack.peek());

        System.out.println("Stack size: " + stack.size());

        System.out.println("\n=== Pop 2 Records ===");

        BoardingRecord popped = stack.pop();

        System.out.println("Popped: " + popped);

        popped = stack.pop();

        System.out.println("Popped: " + popped);

        System.out.println("\n=== Remaining Stack ===");

        stack.printStack();

        System.out.println("Stack size: " + stack.size());

        System.out.println("\n===== TASK 4: AIRPORT SYSTEM =====");

        AirportSystem airport = new AirportSystem();

        System.out.println("\n=== Adding 10 passengers ===");

        airport.addPassenger(new Passenger(101, "Gülay Yılmaz", "TK90", "First", 1));
        airport.addPassenger(new Passenger(102, "Koray Yılmaz", "TK90", "First", 1));
        airport.addPassenger(new Passenger(103, "Jensen Ackles", "TK100", "Economy", 3));
        airport.addPassenger(new Passenger(104, "John Smith", "TK91", "Business", 2));
        airport.addPassenger(new Passenger(105, "Maria Garcia", "TK120", "Economy", 3));
        airport.addPassenger(new Passenger(106, "Lucas Müller", "TK150", "Economy", 3));
        airport.addPassenger(new Passenger(107, "Sophie Martin", "TK89", "Business", 2));
        airport.addPassenger(new Passenger(108, "Zeynep Arslan", "TK78", "First", 1));
        airport.addPassenger(new Passenger(109, "Can Özdemir", "TK250", "Economy", 3));
        airport.addPassenger(new Passenger(110, "Ayşe Demir", "TK5625", "Business", 2));

        System.out.println("\n=== Adding 5 boarding requests ===");

        airport.addBoardingRequest(new BoardingRequest(112, "TK89", System.currentTimeMillis()));
        airport.addBoardingRequest(new BoardingRequest(103, "TK100", System.currentTimeMillis()));
        airport.addBoardingRequest(new BoardingRequest(105, "TK120", System.currentTimeMillis()));
        airport.addBoardingRequest(new BoardingRequest(110, "TK5625", System.currentTimeMillis()));
        airport.addBoardingRequest(new BoardingRequest(106, "TK150", System.currentTimeMillis()));

        System.out.println("\n=== Adding 2 boarding records ===");

        airport.addBoardingRecord(new BoardingRecord(115, "TK590", System.currentTimeMillis()));
        airport.addBoardingRecord(new BoardingRecord(118, "TK264", System.currentTimeMillis()));

        System.out.println("\n=== Processing 4 boarding requests ===");

        airport.processBoardingRequest();
        airport.processBoardingRequest();
        airport.processBoardingRequest();
        airport.processBoardingRequest();

        System.out.println("\n=== Final System State ===");

        airport.printSystemState();

        System.out.println("\n=== Passengers Sorted by Ticket Class ===");

        airport.sortPassengersByTicketClass();
        airport.printPassengers();
    }
}
