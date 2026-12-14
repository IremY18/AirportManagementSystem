/**
 * Your Name:        İrem Yılmaz
 * Your Student ID:  240444011
 */

public class BoardingRequest {

    //It is the ID of the passenger who wants to board
    private int passengerID;
    //It is the flight code of the passenger who wants to board 
    private String flightNumber;
    //It is time the request was created
    private long requestTime;

    //Getters (The fields are private. Due to these methods, other classes read them.)
    public int getPassengerID() {
        return passengerID;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    //Constructor (It creates a record with all of its information.)
    public BoardingRequest(int passengerID, String flightNumber, long requestTime) {
        this.passengerID = passengerID;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    //Override the toString method makes it easier to print request information
    @Override
    public String toString() {
        return "ID: " + passengerID + "  |  Flight: " + flightNumber + "  |  Time: " + new java.util.Date(requestTime);
    }

}
