public class Flight {
    private String flightNumber;
    private String destination;
    private int oryndar;


    public Flight(String flightNumber, String destination, int capacity) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.oryndar = capacity;
    }


    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getCapacity() {
        return oryndar;
    }

    public void setCapacity(int capacity) {
        this.oryndar = capacity;
    }


    public void printInfo() {
        System.out.println("Flight: " + flightNumber + ", Destination: " + destination + ", Capacity: " + oryndar);
    }


    public boolean equals(Flight other) {
        return this.flightNumber.equals(other.flightNumber);
    }
}