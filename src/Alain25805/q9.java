package Alain25805;

import java.util.Scanner;
import java.time.LocalDate;

public class q9 {


    // Custom Exception
    class AirlineDataException extends Exception {
        public AirlineDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws AirlineDataException {
            if (id <= 0) throw new AirlineDataException("ID must be >0");
            if (createdDate == null || updatedDate == null) throw new AirlineDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Airline Class
    class Airline extends Entity {
        private String airlineName, address, contactEmail;

        public Airline(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail) throws AirlineDataException {
            super(id, createdDate, updatedDate);
            if (!contactEmail.contains("@")) throw new AirlineDataException("Invalid email");
            this.airlineName = airlineName;
            this.address = address;
            this.contactEmail = contactEmail;
        }

        public String getAirlineName() { return airlineName; }
        public String getAddress() { return address; }
        public String getContactEmail() { return contactEmail; }
    }

    // Flight Class
    class Flight extends Airline {
        private String flightNumber, destination;
        private LocalDate departureTime;

        public Flight(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                      String flightNumber, String destination, LocalDate departureTime) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail);
            if (departureTime == null || flightNumber.isEmpty() || destination.isEmpty()) throw new AirlineDataException("Invalid flight info");
            this.flightNumber = flightNumber;
            this.destination = destination;
            this.departureTime = departureTime;
        }

        public String getFlightNumber() { return flightNumber; }
        public String getDestination() { return destination; }
        public LocalDate getDepartureTime() { return departureTime; }
    }

    // Passenger Class
    class Passenger extends Flight {
        private String passengerName, passportNumber, nationality;

        public Passenger(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                         String flightNumber, String destination, LocalDate departureTime,
                         String passengerName, String passportNumber, String nationality) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime);
            if (passportNumber.isEmpty() || passengerName.isEmpty() || nationality.isEmpty()) throw new AirlineDataException("Invalid passenger info");
            this.passengerName = passengerName;
            this.passportNumber = passportNumber;
            this.nationality = nationality;
        }

        public String getPassengerName() { return passengerName; }
        public String getPassportNumber() { return passportNumber; }
        public String getNationality() { return nationality; }
    }

    // Seat Class
    class Seat extends Passenger {
        private String seatNumber, seatType;

        public Seat(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                    String flightNumber, String destination, LocalDate departureTime,
                    String passengerName, String passportNumber, String nationality,
                    String seatNumber, String seatType) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality);
            if (!seatType.equalsIgnoreCase("Economy") && !seatType.equalsIgnoreCase("Business")) throw new AirlineDataException("Invalid seat type");
            this.seatNumber = seatNumber;
            this.seatType = seatType;
        }

        public String getSeatNumber() { return seatNumber; }
        public String getSeatType() { return seatType; }
    }

    // Ticket Class
    class Ticket extends Seat {
        private String ticketNumber;
        private double price;

        public Ticket(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                      String flightNumber, String destination, LocalDate departureTime,
                      String passengerName, String passportNumber, String nationality,
                      String seatNumber, String seatType,
                      String ticketNumber, double price) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType);
            if (price <= 0 || ticketNumber.isEmpty()) throw new AirlineDataException("Invalid ticket info");
            this.ticketNumber = ticketNumber;
            this.price = price;
        }

        public String getTicketNumber() { return ticketNumber; }
        public double getPrice() { return price; }
    }

    // Baggage Class
    class Baggage extends Ticket {
        private double baggageWeight, baggageFee;

        public Baggage(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                       String flightNumber, String destination, LocalDate departureTime,
                       String passengerName, String passportNumber, String nationality,
                       String seatNumber, String seatType,
                       String ticketNumber, double price,
                       double baggageWeight, double baggageFee) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price);
            if (baggageWeight < 0 || baggageFee < 0) throw new AirlineDataException("Invalid baggage info");
            this.baggageWeight = baggageWeight;
            this.baggageFee = baggageFee;
        }

        public double getBaggageWeight() { return baggageWeight; }
        public double getBaggageFee() { return baggageFee; }
    }

    // Payment Class
    class Payment extends Baggage {
        private LocalDate paymentDate;
        private String paymentMode;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                       String flightNumber, String destination, LocalDate departureTime,
                       String passengerName, String passportNumber, String nationality,
                       String seatNumber, String seatType,
                       String ticketNumber, double price,
                       double baggageWeight, double baggageFee,
                       LocalDate paymentDate, String paymentMode) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee);
            if (paymentDate == null || paymentMode.isEmpty()) throw new AirlineDataException("Invalid payment info");
            this.paymentDate = paymentDate;
            this.paymentMode = paymentMode;
        }

        public LocalDate getPaymentDate() { return paymentDate; }
        public String getPaymentMode() { return paymentMode; }
    }

    // Invoice Class
    class Invoice extends Payment {
        private double totalFare;

        public Invoice(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                       String flightNumber, String destination, LocalDate departureTime,
                       String passengerName, String passportNumber, String nationality,
                       String seatNumber, String seatType,
                       String ticketNumber, double price,
                       double baggageWeight, double baggageFee,
                       LocalDate paymentDate, String paymentMode) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode);
            this.totalFare = getPrice() + getBaggageFee();
        }

        public double getTotalFare() { return totalFare; }
    }

    // Final TicketRecord Class
    final class TicketRecord extends Invoice {
        public TicketRecord(int id, LocalDate createdDate, LocalDate updatedDate, String airlineName, String address, String contactEmail,
                            String flightNumber, String destination, LocalDate departureTime,
                            String passengerName, String passportNumber, String nationality,
                            String seatNumber, String seatType,
                            String ticketNumber, double price,
                            double baggageWeight, double baggageFee,
                            LocalDate paymentDate, String paymentMode) throws AirlineDataException {
            super(id, createdDate, updatedDate, airlineName, address, contactEmail, flightNumber, destination, departureTime, passengerName, passportNumber, nationality, seatNumber, seatType, ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode);
        }

        public void generateInvoice() {
            System.out.println("202501234: ===== AIRLINE TICKET RECORD =====");
            System.out.println("Passenger: " + getPassengerName() + ", Passport: " + getPassportNumber() + ", Nationality: " + getNationality());
            System.out.println("Flight: " + getFlightNumber() + " to " + getDestination() + ", Departure: " + getDepartureTime());
            System.out.println("Seat: " + getSeatNumber() + " (" + getSeatType() + ")");
            System.out.println("Ticket: " + getTicketNumber() + ", Price: " + getPrice());
            System.out.println("Baggage: " + getBaggageWeight() + "kg, Fee: " + getBaggageFee());
            System.out.println("Payment Mode: " + getPaymentMode() + ", Payment Date: " + getPaymentDate());
            System.out.println("Total Fare: " + getTotalFare());
        }
    }

    // Main Class
    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Airline Name:");
                String airlineName = sc.nextLine();
                System.out.println("Enter Airline Address:");
                String address = sc.nextLine();
                System.out.println("Enter Airline Contact Email:");
                String contactEmail = sc.nextLine();

                System.out.println("Enter Flight Number:");
                String flightNumber = sc.nextLine();
                System.out.println("Enter Destination:");
                String destination = sc.nextLine();
                System.out.println("Enter Departure Date (YYYY-MM-DD):");
                LocalDate departureDate = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Passenger Name:");
                String passengerName = sc.nextLine();
                System.out.println("Enter Passport Number:");
                String passportNumber = sc.nextLine();
                System.out.println("Enter Nationality:");
                String nationality = sc.nextLine();

                System.out.println("Enter Seat Number:");
                String seatNumber = sc.nextLine();
                System.out.println("Enter Seat Type (Economy/Business):");
                String seatType = sc.nextLine();

                System.out.println("Enter Ticket Number:");
                String ticketNumber = sc.nextLine();
                System.out.println("Enter Ticket Price:");
                double price = sc.nextDouble();
                System.out.println("Enter Baggage Weight (kg):");
                double baggageWeight = sc.nextDouble();
                System.out.println("Enter Baggage Fee:");
                double baggageFee = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter Payment Date (YYYY-MM-DD):");
                LocalDate paymentDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Payment Mode:");
                String paymentMode = sc.nextLine();

                TicketRecord record = new TicketRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        airlineName, address, contactEmail,
                        flightNumber, destination, departureDate,
                        passengerName, passportNumber, nationality,
                        seatNumber, seatType,
                        ticketNumber, price,
                        baggageWeight, baggageFee,
                        paymentDate, paymentMode
                );

                record.generateInvoice();

            } catch (AirlineDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }

}
