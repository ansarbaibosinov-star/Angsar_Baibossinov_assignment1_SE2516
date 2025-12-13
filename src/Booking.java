public class Booking {
    private Passenger passenger;
    private Flight flight;
    private String seatNumber;


    public Booking(Passenger passenger, Flight flight, String seatNumber) {
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void printInfo() {
        System.out.println("Booking: Passenger " + passenger.getName() +
                " | Flight " + flight.getFlightNumber() +
                " | Seat " + seatNumber);
    }


    public boolean equals(Booking other) {
        return this.passenger.equals(other.passenger)
                && this.flight.equals(other.flight)
                && this.seatNumber.equals(other.seatNumber);
    }
}
