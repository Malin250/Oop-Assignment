package Alain25805;
import java.util.Scanner;
import java.time.LocalDate;
public class q4 {

    // Custom Exception
    class HotelDataException extends Exception {
        public HotelDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws HotelDataException {
            if (id <= 0) throw new HotelDataException("ID must be > 0");
            if (createdDate == null || updatedDate == null) throw new HotelDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Hotel Class
    class Hotel extends Entity {
        private String hotelName, address, phoneNumber, email;

        public Hotel(int id, LocalDate createdDate, LocalDate updatedDate,
                     String hotelName, String address, String phoneNumber, String email) throws HotelDataException {
            super(id, createdDate, updatedDate);
            if (!phoneNumber.matches("\\d{10}") || !email.contains("@"))
                throw new HotelDataException("Invalid phone/email format");
            this.hotelName = hotelName;
            this.address = address;
            this.phoneNumber = phoneNumber;
            this.email = email;
        }

        public String getHotelName() { return hotelName; }
        public String getAddress() { return address; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getEmail() { return email; }
    }

    // Room Class
    class Room extends Hotel {
        private int roomNumber;
        private String roomType;
        private double pricePerNight;

        public Room(int id, LocalDate createdDate, LocalDate updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    int roomNumber, String roomType, double pricePerNight) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email);
            if (pricePerNight <= 0) throw new HotelDataException("Price per night must be > 0");
            this.roomNumber = roomNumber;
            this.roomType = roomType;
            this.pricePerNight = pricePerNight;
        }

        public int getRoomNumber() { return roomNumber; }
        public String getRoomType() { return roomType; }
        public double getPricePerNight() { return pricePerNight; }
    }

    // Customer Class
    class Customer extends Room {
        private String customerName, customerEmail, contactNumber;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                        String hotelName, String address, String phoneNumber, String email,
                        int roomNumber, String roomType, double pricePerNight,
                        String customerName, String customerEmail, String contactNumber) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight);
            if (!customerEmail.contains("@") || !contactNumber.matches("\\d{10}"))
                throw new HotelDataException("Invalid customer email or phone");
            this.customerName = customerName;
            this.customerEmail = customerEmail;
            this.contactNumber = contactNumber;
        }

        public String getCustomerName() { return customerName; }
        public String getCustomerEmail() { return customerEmail; }
        public String getContactNumber() { return contactNumber; }
    }

    // Booking Class
    class Booking extends Customer {
        private LocalDate bookingDate, checkInDate, checkOutDate;

        public Booking(int id, LocalDate createdDate, LocalDate updatedDate,
                       String hotelName, String address, String phoneNumber, String email,
                       int roomNumber, String roomType, double pricePerNight,
                       String customerName, String customerEmail, String contactNumber,
                       LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight,
                    customerName, customerEmail, contactNumber);
            if (bookingDate == null || checkInDate == null || checkOutDate == null)
                throw new HotelDataException("Dates cannot be null");
            this.bookingDate = bookingDate;
            this.checkInDate = checkInDate;
            this.checkOutDate = checkOutDate;
        }

        public LocalDate getBookingDate() { return bookingDate; }
        public LocalDate getCheckInDate() { return checkInDate; }
        public LocalDate getCheckOutDate() { return checkOutDate; }
    }

    // Service Class
    class Service extends Booking {
        private String serviceName;
        private double serviceCost;

        public Service(int id, LocalDate createdDate, LocalDate updatedDate,
                       String hotelName, String address, String phoneNumber, String email,
                       int roomNumber, String roomType, double pricePerNight,
                       String customerName, String customerEmail, String contactNumber,
                       LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                       String serviceName, double serviceCost) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                    roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                    bookingDate, checkInDate, checkOutDate);
            if (serviceCost <= 0) throw new HotelDataException("Service cost must be >0");
            this.serviceName = serviceName;
            this.serviceCost = serviceCost;
        }

        public String getServiceName() { return serviceName; }
        public double getServiceCost() { return serviceCost; }
    }

    // Payment Class
    class Payment extends Service {
        private String paymentMethod;
        private LocalDate paymentDate;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                       String hotelName, String address, String phoneNumber, String email,
                       int roomNumber, String roomType, double pricePerNight,
                       String customerName, String customerEmail, String contactNumber,
                       LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                       String serviceName, double serviceCost,
                       String paymentMethod, LocalDate paymentDate) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight,
                    customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost);
            if (paymentMethod.isEmpty() || paymentDate == null)
                throw new HotelDataException("Invalid payment details");
            this.paymentMethod = paymentMethod;
            this.paymentDate = paymentDate;
        }

        public String getPaymentMethod() { return paymentMethod; }
        public LocalDate getPaymentDate() { return paymentDate; }
    }

    // Bill Class
    class Bill extends Payment {
        private double roomCharge, serviceCharge, totalBill;

        public Bill(int id, LocalDate createdDate, LocalDate updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    int roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber,
                    LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                    String serviceName, double serviceCost,
                    String paymentMethod, LocalDate paymentDate) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                    roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                    bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate);
            this.roomCharge = getPricePerNight();
            this.serviceCharge = getServiceCost();
            this.totalBill = roomCharge + serviceCharge;
        }

        public double getTotalBill() { return totalBill; }
    }

    // Feedback Class
    class Feedback extends Bill {
        private int rating;
        private String comments;

        public Feedback(int id, LocalDate createdDate, LocalDate updatedDate,
                        String hotelName, String address, String phoneNumber, String email,
                        int roomNumber, String roomType, double pricePerNight,
                        String customerName, String customerEmail, String contactNumber,
                        LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                        String serviceName, double serviceCost,
                        String paymentMethod, LocalDate paymentDate,
                        int rating, String comments) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                    roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                    bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate);
            if (rating < 1 || rating > 5) throw new HotelDataException("Rating must be 1-5");
            this.rating = rating;
            this.comments = comments;
        }

        public int getRating() { return rating; }
        public String getComments() { return comments; }
    }

    // Final ReservationRecord Class
    final class ReservationRecord extends Feedback {
        public ReservationRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                                 String hotelName, String address, String phoneNumber, String email,
                                 int roomNumber, String roomType, double pricePerNight,
                                 String customerName, String customerEmail, String contactNumber,
                                 LocalDate bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                                 String serviceName, double serviceCost,
                                 String paymentMethod, LocalDate paymentDate,
                                 int rating, String comments) throws HotelDataException {
            super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                    roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber,
                    bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate,
                    rating, comments);
        }

        public void generateBill() {
            System.out.println("202501234: ===== RESERVATION BILL =====");
            System.out.println("Hotel: " + getHotelName() + ", Room: " + getRoomNumber() + " (" + getRoomType() + ")");
            System.out.println("Customer: " + getCustomerName() + ", Contact: " + getCustomerEmail());
            System.out.println("Service: " + getServiceName() + ", Cost: " + getServiceCost());
            System.out.println("Payment Method: " + getPaymentMethod() + ", Date: " + getPaymentDate());
            System.out.println("Total Bill: " + getTotalBill());
            System.out.println("Feedback: " + getRating() + " stars - " + getComments());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Hotel Name:");
                String hotelName = sc.nextLine();
                System.out.println("Enter Hotel Address:");
                String hotelAddress = sc.nextLine();
                System.out.println("Enter Hotel Phone (10 digits):");
                String hotelPhone = sc.nextLine();
                System.out.println("Enter Hotel Email:");
                String hotelEmail = sc.nextLine();

                System.out.println("Enter Room Number:");
                int roomNumber = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Room Type:");
                String roomType = sc.nextLine();
                System.out.println("Enter Price per Night:");
                double pricePerNight = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Customer Name:");
                String customerName = sc.nextLine();
                System.out.println("Enter Customer Email:");
                String customerEmail = sc.nextLine();
                System.out.println("Enter Customer Contact Number (10 digits):");
                String contact = sc.nextLine();

                System.out.println("Enter Booking Date (YYYY-MM-DD):");
                LocalDate bookingDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Check-in Date (YYYY-MM-DD):");
                LocalDate checkIn = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Check-out Date (YYYY-MM-DD):");
                LocalDate checkOut = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Service Name:");
                String serviceName = sc.nextLine();
                System.out.println("Enter Service Cost:");
                double serviceCost = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Payment Method:");
                String paymentMethod = sc.nextLine();
                System.out.println("Enter Payment Date (YYYY-MM-DD):");
                LocalDate paymentDate = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Feedback Rating (1-5):");
                int rating = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Feedback Comments:");
                String comments = sc.nextLine();

                ReservationRecord record = new ReservationRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        hotelName, hotelAddress, hotelPhone, hotelEmail,
                        roomNumber, roomType, pricePerNight,
                        customerName, customerEmail, contact,
                        bookingDate, checkIn, checkOut,
                        serviceName, serviceCost,
                        paymentMethod, paymentDate,
                        rating, comments
                );

                record.generateBill();

            } catch (HotelDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }

}
