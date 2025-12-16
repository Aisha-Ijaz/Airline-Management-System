import java.util.Scanner;

abstract class Person{
    private String name;
    private int id;
    private String email;
    Person(String name, int id, String email){
        this.name = name;
        this.id = id;
        this.email = email;
    }
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        if(name!=null && !name.isEmpty() && name.matches("[a-zA-Z]+")){
            this.name = name;
        }
        else{
            System.out.println("❌ Invalid Name. Only letters and spaces are allowed.");
        }
    }
    public void setId(int id) {
        if(id>0){
            this.id = id;
        }else{
            System.out.println("❌ Invalid ID. Must be positive Number.");
        }

    }

    public void setEmail(String email) {
        if(email!=null && email.contains("@") && email.contains(".")){
            this.email = email;
        } else{
            System.out.println("❌ Invalid Email format.");
        }

    }
    public abstract void showDetails();
}

class Passenger extends Person{
    private String passportNumber;
    private String contact;
    Passenger(String name, int id,String email, String contact, String passportNumber){
        super(name,id,email);
        this.contact = contact;
        this.passportNumber = passportNumber;
    }

    public String getContact() {
        return contact;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setContact(String contact) {
        if(contact != null && contact.length() ==11) {
            this.contact = contact;
        } else {
            System.out.println("❌ Invalid contact number. Must be 11 digits.");
        }
    }

    public void setPassportNumber(String passportNumber) {
        if(passportNumber != null && passportNumber.length() >=8){
            this.passportNumber = passportNumber;
        }else{
            System.out.println("Invalid Passport Number. Must be at least 8 characters.");
        }
    }

    @Override
    public void showDetails() {
        System.out.println("----- Passenger Details -------");
        System.out.println("Passenger Name: "+ getName());
        System.out.println("ID: "+ getId());
        System.out.println("Passport Number: "+ getPassportNumber());
        System.out.println("Email: "+getEmail());
        System.out.println("Contact: "+ getContact());
        System.out.println("--------------------------");
    }
}

class Flight{
    private String flightNumber;
    private String airline;
    private String source;
    private String destination;
    private int capacity;
    private int availableSeats;
    private double ticketPrice;
    Flight(String flightNumber, String airline, String source, String destination, int capacity, double ticketPrice){
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.capacity = capacity;
        this.availableSeats = capacity;
        this.ticketPrice = ticketPrice;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean bookSeat(){
        if(availableSeats>0){
            availableSeats--;
            return true;
        }else{
            return false;
        }
    }
    public void cancelSeat(){
        if(availableSeats<capacity){
            availableSeats++;
        }
    }
    public void displayInfo(){
        System.out.println("----- Flight Details -----");
        System.out.println("Flight: "+ flightNumber);
        System.out.println("Airline: "+ airline);
        System.out.println("From: "+ source );
        System.out.println("to destination: " + destination);
        System.out.println("Seats Available: "+ availableSeats);
        System.out.println("Ticket Price: "+ ticketPrice);
        System.out.println("-------------------------------");
    }
}

class Booking {
    private static int bookingCounter = 1;
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private String seatNumber;

    public Booking(Passenger passenger, Flight flight) {
        this.bookingId = "B" + bookingCounter++;
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = "A" + (flight.getCapacity() - flight.getAvailableSeats() + 1);
    }

    public boolean bookFlight() {
        if(flight.bookSeat()) {
            System.out.println("✅ Booking successful! ID: " + bookingId);
            System.out.println(passenger.getName() + " booked " + flight.getFlightNumber());
            System.out.println("Seat: " + seatNumber);
            return true;
        } else {
            System.out.println("❌ No seats available!");
            return false;
        }
    }

    public void cancelBooking() {
        flight.cancelSeat();
        System.out.println("✅ Booking cancelled: " + bookingId);
    }

    public void showBooking() {
        System.out.println("--- Booking Info ---");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Flight: " + flight.getFlightNumber());
        System.out.println("From: " + flight.getSource() + " to " + flight.getDestination());
        System.out.println("Seat: " + seatNumber);
        System.out.println("-------------------");
    }

    public boolean bookFlight(String specialSeat) {
        this.seatNumber = specialSeat;
        return bookFlight();
    }

    public String getBookingId() { return bookingId; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }
}



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Flight f = new Flight("PK-12","PIA","Pakistan","Germany",15, 50000);
        Passenger currentPassenger = null;
        Booking booking = null;
        while (true) {

            System.out.println("\n====== AIRLINE MANAGEMENT SYSTEM ======");
            System.out.println("1. Book a Flight");
            System.out.println("2. Cancel Booking");
            System.out.println("3. Show Booking Details");
            System.out.println("4. Show Flight Details");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Enter Passenger Details ---");
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Contact: ");
                    String contact = sc.nextLine();

                    System.out.print("Passport Number: ");
                    String passport = sc.nextLine();

                    boolean validData = true;

                    if(!name.matches("[a-zA-Z]+")) {
                        System.out.println("❌ Invalid Name. Only letters allowed.");
                        validData = false;
                    }

                    if(id <= 0) {
                        System.out.println("❌ Invalid ID. Must be positive number.");
                        validData = false;
                    }

                    if(contact.length() != 11) {
                        System.out.println("❌ Invalid contact. Must be 11 digits.");
                        validData = false;
                    }

                    if(passport.length() < 8) {
                        System.out.println("❌ Invalid passport. Must be at least 8 characters.");
                        validData = false;
                    }

                    if(validData) {
                        Passenger p = new Passenger(name, id, email, contact, passport);
                        booking = new Booking(p, f);

                        if (booking.bookFlight()) {
                            System.out.println("🎉 Flight booked successfully!");
                        } else {
                            System.out.println("❌ Booking failed! No seats available.");
                            booking = null;
                        }
                    }else{
                        System.out.println("❌ Invalid data! Flight cannot be booked.");
                        System.out.println(" Please enter correct data and try again.");
                        }
                    break;

                case 2:
                    if (booking != null) {
                        booking.cancelBooking();
                        System.out.println("Booking cancelled!");
                    } else {
                        System.out.println("No booking found!");
                    }
                    break;

                case 3:
                    if (booking != null) {
                        booking.showBooking();
                    } else {
                        System.out.println("No booking to show!");
                    }
                    break;

                case 4:
                    f.displayInfo();
                    break;

                case 5:
                    System.out.println("Thank You for using Airline Management System");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }
}
