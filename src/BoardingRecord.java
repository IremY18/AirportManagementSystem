/**
 * Your Name:        İrem Yılmaz
 * Your Student ID:  240444011
 */

public class BoardingRecord {
    //It is the ID of the passenger who boarded
    private int passengerID;
    //It is the flight code the passenger boarded
    private String flightNumber;
    //It is the time the record was created
    private long requestTime;

    //Constructor (It creates a record with all of its information)
    public BoardingRecord(int passengerID, String flightNumber, long requestTime) {
        this.passengerID = passengerID;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    //Getters (The fields are private. Due to these methods, other classes read them)
    public int getPassengerID() {
        return passengerID;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    //Override toString method to makes it easier to print record information
    public String toString() {
        return "ID: " + passengerID + "  |  Flight: " + flightNumber + "  |  Time: " + new java.util.Date(requestTime);
    }
}
