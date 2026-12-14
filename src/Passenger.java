/**
 * Your Name:        İrem Yılmaz
 * Your Student ID:  240444011
 */

public class Passenger {

    //It used to search and remove passengers
    private int passengerID;
    //Full name of the passengers
    private String name;
    //It links to passenger to a flight
    private String flightNumber;
    //It used for sorting and seat zones
    private String ticketClass;
    //It shows that who boarding first or last
    private int boardingGroup;

    //Getters
    public int getPassengerID() {
        return passengerID;
    }
    public String getName() {
        return name;
    }
    public String getFlightNumber() {
        return flightNumber;
    }
    public String getTicketClass() {
        return ticketClass;
    }
    public int getBoardingGroup() {
        return boardingGroup;
    }

    //Constructor
    public Passenger (int passengerID, String name, String flightNumber, String ticketClass, int boardingGroup) {

        this.passengerID = passengerID;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    //Override the toString method to makes it easier to print passenger information
    @Override

    public String toString() {
        return "ID: " + passengerID + "  |  Name: " + name + "  |  Flight: " + flightNumber + "  |  Class: " + ticketClass + "  |  Group: " + boardingGroup;
    }
}
