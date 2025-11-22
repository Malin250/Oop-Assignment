package Alain25805;

import java.util.Scanner;
import java.time.LocalDate;

public class q5 {

    // Custom Exception
    class RentalDataException extends Exception {
        public RentalDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws RentalDataException {
            if (id <= 0) throw new RentalDataException("ID must be > 0");
            if (createdDate == null || updatedDate == null) throw new RentalDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Company Class
    class Company extends Entity {
        private String companyName, address, phoneNumber;

        public Company(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber) throws RentalDataException {
            super(id, createdDate, updatedDate);
            if (!phoneNumber.matches("\\d{10}")) throw new RentalDataException("Phone must be 10 digits");
            this.companyName = companyName;
            this.address = address;
            this.phoneNumber = phoneNumber;
        }

        public String getCompanyName() { return companyName; }
        public String getAddress() { return address; }
        public String getPhoneNumber() { return phoneNumber; }
    }

    // Branch Class
    class Branch extends Company {
        private String branchName, locationCode;

        public Branch(int id, LocalDate createdDate, LocalDate updatedDate,
                      String companyName, String address, String phoneNumber,
                      String branchName, String locationCode) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber);
            if (locationCode.length() < 3) throw new RentalDataException("Location code must be >=3 chars");
            this.branchName = branchName;
            this.locationCode = locationCode;
        }

        public String getBranchName() { return branchName; }
        public String getLocationCode() { return locationCode; }
    }

    // Vehicle Class
    class Vehicle extends Branch {
        private String vehicleType, registrationNumber;
        private double dailyRate;

        public Vehicle(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber,
                       String branchName, String locationCode,
                       String vehicleType, String registrationNumber, double dailyRate) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode);
            if (dailyRate <= 0) throw new RentalDataException("Daily rate must be >0");
            this.vehicleType = vehicleType;
            this.registrationNumber = registrationNumber;
            this.dailyRate = dailyRate;
        }

        public String getVehicleType() { return vehicleType; }
        public String getRegistrationNumber() { return registrationNumber; }
        public double getDailyRate() { return dailyRate; }
    }

    // Customer Class
    class Customer extends Vehicle {
        private String customerName, licenseNumber, contactNumber;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                        String companyName, String address, String phoneNumber,
                        String branchName, String locationCode,
                        String vehicleType, String registrationNumber, double dailyRate,
                        String customerName, String licenseNumber, String contactNumber) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate);
            if (licenseNumber.isEmpty() || contactNumber.isEmpty()) throw new RentalDataException("License/contact cannot be empty");
            this.customerName = customerName;
            this.licenseNumber = licenseNumber;
            this.contactNumber = contactNumber;
        }

        public String getCustomerName() { return customerName; }
        public String getLicenseNumber() { return licenseNumber; }
        public String getContactNumber() { return contactNumber; }
    }

    // Rental Class
    class Rental extends Customer {
        private LocalDate rentalDate, returnDate;
        private int rentalDays;

        public Rental(int id, LocalDate createdDate, LocalDate updatedDate,
                      String companyName, String address, String phoneNumber,
                      String branchName, String locationCode,
                      String vehicleType, String registrationNumber, double dailyRate,
                      String customerName, String licenseNumber, String contactNumber,
                      LocalDate rentalDate, LocalDate returnDate, int rentalDays) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber);
            if (rentalDays <= 0) throw new RentalDataException("Rental days must be >0");
            this.rentalDate = rentalDate;
            this.returnDate = returnDate;
            this.rentalDays = rentalDays;
        }

        public LocalDate getRentalDate() { return rentalDate; }
        public LocalDate getReturnDate() { return returnDate; }
        public int getRentalDays() { return rentalDays; }
    }

    // Charge Class
    class Charge extends Rental {
        private double rentalCharge, penaltyCharge;

        public Charge(int id, LocalDate createdDate, LocalDate updatedDate,
                      String companyName, String address, String phoneNumber,
                      String branchName, String locationCode,
                      String vehicleType, String registrationNumber, double dailyRate,
                      String customerName, String licenseNumber, String contactNumber,
                      LocalDate rentalDate, LocalDate returnDate, int rentalDays,
                      double penaltyCharge) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays);
            if (penaltyCharge < 0) throw new RentalDataException("Penalty cannot be negative");
            this.rentalCharge = getDailyRate() * rentalDays;
            this.penaltyCharge = penaltyCharge;
        }

        public double getRentalCharge() { return rentalCharge; }
        public double getPenaltyCharge() { return penaltyCharge; }
    }

    class Payment extends Charge {
        private String paymentMode, transactionId;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber,
                       String branchName, String locationCode,
                       String vehicleType, String registrationNumber, double dailyRate,
                       String customerName, String licenseNumber, String contactNumber,
                       LocalDate rentalDate, LocalDate returnDate, int rentalDays,
                       double penaltyCharge,
                       String paymentMode, String transactionId) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays, penaltyCharge);
            if (paymentMode.isEmpty() || transactionId.isEmpty()) throw new RentalDataException("Payment info cannot be empty");
            this.paymentMode = paymentMode;
            this.transactionId = transactionId;
        }

        public String getPaymentMode() { return paymentMode; }
        public String getTransactionId() { return transactionId; }
    }

    // Invoice Class
    class Invoice extends Payment {
        private double totalCharge;

        public Invoice(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber,
                       String branchName, String locationCode,
                       String vehicleType, String registrationNumber, double dailyRate,
                       String customerName, String licenseNumber, String contactNumber,
                       LocalDate rentalDate, LocalDate returnDate, int rentalDays,
                       double penaltyCharge,
                       String paymentMode, String transactionId) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays, penaltyCharge, paymentMode, transactionId);
            this.totalCharge = getRentalCharge() + getPenaltyCharge();
        }

        public double getTotalCharge() { return totalCharge; }
    }

    // Final RentalRecord Class
    final class RentalRecord extends Invoice {
        public RentalRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                            String companyName, String address, String phoneNumber,
                            String branchName, String locationCode,
                            String vehicleType, String registrationNumber, double dailyRate,
                            String customerName, String licenseNumber, String contactNumber,
                            LocalDate rentalDate, LocalDate returnDate, int rentalDays,
                            double penaltyCharge,
                            String paymentMode, String transactionId) throws RentalDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays, penaltyCharge, paymentMode, transactionId);
        }

        public void calculateTotalCharge() {
            System.out.println("202501234: ===== VEHICLE RENTAL BILL =====");
            System.out.println("Customer: " + getCustomerName() + ", License: " + getLicenseNumber());
            System.out.println("Vehicle: " + getVehicleType() + ", Reg#: " + getRegistrationNumber());
            System.out.println("Rental Days: " + getRentalDays() + ", Daily Rate: " + getDailyRate());
            System.out.println("Rental Charge: " + getRentalCharge() + ", Penalty: " + getPenaltyCharge());
            System.out.println("Payment Mode: " + getPaymentMode() + ", Transaction ID: " + getTransactionId());
            System.out.println("Total Charge: " + getTotalCharge());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Company Name:");
                String companyName = sc.nextLine();
                System.out.println("Enter Company Address:");
                String companyAddress = sc.nextLine();
                System.out.println("Enter Company Phone (10 digits):");
                String companyPhone = sc.nextLine();

                System.out.println("Enter Branch Name:");
                String branchName = sc.nextLine();
                System.out.println("Enter Branch Location Code (≥3 chars):");
                String locationCode = sc.nextLine();

                System.out.println("Enter Vehicle Type:");
                String vehicleType = sc.nextLine();
                System.out.println("Enter Vehicle Registration Number:");
                String regNumber = sc.nextLine();
                System.out.println("Enter Daily Rate:");
                double dailyRate = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Customer Name:");
                String customerName = sc.nextLine();
                System.out.println("Enter Customer License Number:");
                String license = sc.nextLine();
                System.out.println("Enter Customer Contact Number:");
                String contact = sc.nextLine();

                System.out.println("Enter Rental Date (YYYY-MM-DD):");
                LocalDate rentalDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Return Date (YYYY-MM-DD):");
                LocalDate returnDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Number of Rental Days:");
                int rentalDays = sc.nextInt();
                System.out.println("Enter Penalty Charge:");
                double penalty = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Payment Mode:");
                String paymentMode = sc.nextLine();
                System.out.println("Enter Transaction ID:");
                String transactionId = sc.nextLine();

                RentalRecord record = new RentalRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        companyName, companyAddress, companyPhone,
                        branchName, locationCode,
                        vehicleType, regNumber, dailyRate,
                        customerName, license, contact,
                        rentalDate, returnDate, rentalDays,
                        penalty, paymentMode, transactionId
                );

                record.calculateTotalCharge();

            } catch (RentalDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }
}
