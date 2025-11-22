package Alain25805;
import java.util.Scanner;
import java.time.LocalDate;

public class q7 {

    // Custom Exception
    class RealEstateDataException extends Exception {
        public RealEstateDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws RealEstateDataException {
            if (id <= 0) throw new RealEstateDataException("ID must be >0");
            if (createdDate == null || updatedDate == null) throw new RealEstateDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Agency Class
    class Agency extends Entity {
        private String agencyName, location, phoneNumber;

        public Agency(int id, LocalDate createdDate, LocalDate updatedDate, String agencyName, String location, String phoneNumber) throws RealEstateDataException {
            super(id, createdDate, updatedDate);
            if (!phoneNumber.matches("\\d{10}")) throw new RealEstateDataException("Invalid phone number");
            this.agencyName = agencyName;
            this.location = location;
            this.phoneNumber = phoneNumber;
        }

        public String getAgencyName() { return agencyName; }
        public String getLocation() { return location; }
        public String getPhoneNumber() { return phoneNumber; }
    }

    // Agent Class
    class Agent extends Agency {
        private String agentName, email, licenseNumber;

        public Agent(int id, LocalDate createdDate, LocalDate updatedDate,
                     String agencyName, String location, String phoneNumber,
                     String agentName, String email, String licenseNumber) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber);
            if (!email.contains("@") || licenseNumber.isEmpty()) throw new RealEstateDataException("Invalid email or license");
            this.agentName = agentName;
            this.email = email;
            this.licenseNumber = licenseNumber;
        }

        public String getAgentName() { return agentName; }
        public String getEmail() { return email; }
        public String getLicenseNumber() { return licenseNumber; }
    }

    // Property Class
    class Property extends Agent {
        private String propertyCode, propertyType;
        private double price;

        public Property(int id, LocalDate createdDate, LocalDate updatedDate,
                        String agencyName, String location, String phoneNumber,
                        String agentName, String email, String licenseNumber,
                        String propertyCode, String propertyType, double price) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber);
            if (price <= 0) throw new RealEstateDataException("Price must be >0");
            this.propertyCode = propertyCode;
            this.propertyType = propertyType;
            this.price = price;
        }

        public String getPropertyCode() { return propertyCode; }
        public String getPropertyType() { return propertyType; }
        public double getPrice() { return price; }
    }

    // Seller Class
    class Seller extends Property {
        private String sellerName, contactNumber;

        public Seller(int id, LocalDate createdDate, LocalDate updatedDate,
                      String agencyName, String location, String phoneNumber,
                      String agentName, String email, String licenseNumber,
                      String propertyCode, String propertyType, double price,
                      String sellerName, String contactNumber) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, email, licenseNumber, propertyCode, propertyType, price);
            if (contactNumber.isEmpty()) throw new RealEstateDataException("Seller contact cannot be empty");
            this.sellerName = sellerName;
            this.contactNumber = contactNumber;
        }

        public String getSellerName() { return sellerName; }
        public String getContactNumber() { return contactNumber; }
    }

    // Buyer Class
    class Buyer extends Seller {
        private String buyerName, email;

        public Buyer(int id, LocalDate createdDate, LocalDate updatedDate,
                     String agencyName, String location, String phoneNumber,
                     String agentName, String emailAgent, String licenseNumber,
                     String propertyCode, String propertyType, double price,
                     String sellerName, String sellerContact,
                     String buyerName, String buyerEmail) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber, propertyCode, propertyType, price, sellerName, sellerContact);
            if (!buyerEmail.contains("@")) throw new RealEstateDataException("Invalid buyer email");
            this.buyerName = buyerName;
            this.email = buyerEmail;
        }

        public String getBuyerName() { return buyerName; }
        public String getEmail() { return email; }
    }

    // Agreement Class
    class Agreement extends Buyer {
        private LocalDate agreementDate;
        private String terms;

        public Agreement(int id, LocalDate createdDate, LocalDate updatedDate,
                         String agencyName, String location, String phoneNumber,
                         String agentName, String emailAgent, String licenseNumber,
                         String propertyCode, String propertyType, double price,
                         String sellerName, String sellerContact,
                         String buyerName, String buyerEmail,
                         LocalDate agreementDate, String terms) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber, propertyCode, propertyType, price, sellerName, sellerContact, buyerName, buyerEmail);
            if (terms.isEmpty()) throw new RealEstateDataException("Agreement terms cannot be empty");
            this.agreementDate = agreementDate;
            this.terms = terms;
        }

        public LocalDate getAgreementDate() { return agreementDate; }
        public String getTerms() { return terms; }
    }

    // Payment Class
    class Payment extends Agreement {
        private double paymentAmount;
        private LocalDate paymentDate;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                       String agencyName, String location, String phoneNumber,
                       String agentName, String emailAgent, String licenseNumber,
                       String propertyCode, String propertyType, double price,
                       String sellerName, String sellerContact,
                       String buyerName, String buyerEmail,
                       LocalDate agreementDate, String terms,
                       double paymentAmount, LocalDate paymentDate) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber, propertyCode, propertyType, price, sellerName, sellerContact, buyerName, buyerEmail, agreementDate, terms);
            if (paymentAmount <= 0 || paymentDate == null) throw new RealEstateDataException("Invalid payment");
            this.paymentAmount = paymentAmount;
            this.paymentDate = paymentDate;
        }

        public double getPaymentAmount() { return paymentAmount; }
        public LocalDate getPaymentDate() { return paymentDate; }
    }

    // Commission Class
    class Commission extends Payment {
        private double commissionRate, commissionAmount;

        public Commission(int id, LocalDate createdDate, LocalDate updatedDate,
                          String agencyName, String location, String phoneNumber,
                          String agentName, String emailAgent, String licenseNumber,
                          String propertyCode, String propertyType, double price,
                          String sellerName, String sellerContact,
                          String buyerName, String buyerEmail,
                          LocalDate agreementDate, String terms,
                          double paymentAmount, LocalDate paymentDate,
                          double commissionRate) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber, propertyCode, propertyType, price, sellerName, sellerContact, buyerName, buyerEmail, agreementDate, terms, paymentAmount, paymentDate);
            if (commissionRate < 0) throw new RealEstateDataException("Commission rate must be >=0");
            this.commissionRate = commissionRate;
            this.commissionAmount = getPrice() * commissionRate / 100;
        }

        public double getCommissionRate() { return commissionRate; }
        public double getCommissionAmount() { return commissionAmount; }
    }

    // Final RealEstateRecord Class
    final class RealEstateRecord extends Commission {
        public RealEstateRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                                String agencyName, String location, String phoneNumber,
                                String agentName, String emailAgent, String licenseNumber,
                                String propertyCode, String propertyType, double price,
                                String sellerName, String sellerContact,
                                String buyerName, String buyerEmail,
                                LocalDate agreementDate, String terms,
                                double paymentAmount, LocalDate paymentDate,
                                double commissionRate) throws RealEstateDataException {
            super(id, createdDate, updatedDate, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber, propertyCode, propertyType, price, sellerName, sellerContact, buyerName, buyerEmail, agreementDate, terms, paymentAmount, paymentDate, commissionRate);
        }

        public void calculateCommission() {
            System.out.println("202501234: ===== REAL ESTATE TRANSACTION RECORD =====");
            System.out.println("Property: " + getPropertyType() + ", Code: " + getPropertyCode() + ", Price: " + getPrice());
            System.out.println("Seller: " + getSellerName() + ", Buyer: " + getBuyerName());
            System.out.println("Payment Amount: " + getPaymentAmount() + ", Payment Date: " + getPaymentDate());
            System.out.println("Commission Rate: " + getCommissionRate() + "%, Commission Amount: " + getCommissionAmount());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Agency Name:");
                String agencyName = sc.nextLine();
                System.out.println("Enter Location:");
                String location = sc.nextLine();
                System.out.println("Enter Phone Number (10 digits):");
                String phone = sc.nextLine();

                System.out.println("Enter Agent Name:");
                String agentName = sc.nextLine();
                System.out.println("Enter Agent Email:");
                String emailAgent = sc.nextLine();
                System.out.println("Enter Agent License Number:");
                String license = sc.nextLine();

                System.out.println("Enter Property Code:");
                String propertyCode = sc.nextLine();
                System.out.println("Enter Property Type:");
                String propertyType = sc.nextLine();
                System.out.println("Enter Property Price:");
                double price = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Seller Name:");
                String sellerName = sc.nextLine();
                System.out.println("Enter Seller Contact:");
                String sellerContact = sc.nextLine();

                System.out.println("Enter Buyer Name:");
                String buyerName = sc.nextLine();
                System.out.println("Enter Buyer Email:");
                String buyerEmail = sc.nextLine();

                System.out.println("Enter Agreement Date (YYYY-MM-DD):");
                LocalDate agreementDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Agreement Terms:");
                String terms = sc.nextLine();

                System.out.println("Enter Payment Amount:");
                double paymentAmount = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter Payment Date (YYYY-MM-DD):");
                LocalDate paymentDate = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Commission Rate (%):");
                double commissionRate = sc.nextDouble();

                RealEstateRecord record = new RealEstateRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        agencyName, location, phone,
                        agentName, emailAgent, license,
                        propertyCode, propertyType, price,
                        sellerName, sellerContact,
                        buyerName, buyerEmail,
                        agreementDate, terms,
                        paymentAmount, paymentDate,
                        commissionRate
                );

                record.calculateCommission();

            } catch (RealEstateDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }

}
