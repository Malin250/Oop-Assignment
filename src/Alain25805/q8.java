package Alain25805;

import java.util.Scanner;
import java.time.LocalDate;

public class q8 {

    // Custom Exception
    class LibraryDataException extends Exception {
        public LibraryDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws LibraryDataException {
            if (id <= 0) throw new LibraryDataException("ID must be >0");
            if (createdDate == null || updatedDate == null) throw new LibraryDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Library Class
    class Library extends Entity {
        private String libraryName, location, phoneNumber;

        public Library(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber) throws LibraryDataException {
            super(id, createdDate, updatedDate);
            if (!phoneNumber.matches("\\d{10}")) throw new LibraryDataException("Invalid phone number");
            this.libraryName = libraryName;
            this.location = location;
            this.phoneNumber = phoneNumber;
        }

        public String getLibraryName() { return libraryName; }
        public String getLocation() { return location; }
        public String getPhoneNumber() { return phoneNumber; }
    }

    // Section Class
    class Section extends Library {
        private String sectionName, sectionCode;

        public Section(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber, String sectionName, String sectionCode) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber);
            if (sectionCode.length() < 3) throw new LibraryDataException("Section code must be >=3 chars");
            this.sectionName = sectionName;
            this.sectionCode = sectionCode;
        }

        public String getSectionName() { return sectionName; }
        public String getSectionCode() { return sectionCode; }
    }

    // Book Class
    class Book extends Section {
        private String title, author, ISBN;

        public Book(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                    String sectionName, String sectionCode, String title, String author, String ISBN) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode);
            if (ISBN.length() < 10) throw new LibraryDataException("ISBN must be >=10 chars");
            this.title = title;
            this.author = author;
            this.ISBN = ISBN;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getISBN() { return ISBN; }
    }

    // Member Class
    class Member extends Book {
        private String memberName;
        private int memberId;
        private String contactNumber;

        public Member(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                      String sectionName, String sectionCode, String title, String author, String ISBN,
                      String memberName, int memberId, String contactNumber) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN);
            if (memberId <= 0) throw new LibraryDataException("Member ID must be >0");
            this.memberName = memberName;
            this.memberId = memberId;
            this.contactNumber = contactNumber;
        }

        public String getMemberName() { return memberName; }
        public int getMemberId() { return memberId; }
        public String getContactNumber() { return contactNumber; }
    }

    // Borrow Class
    class Borrow extends Member {
        private LocalDate borrowDate, returnDate;

        public Borrow(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                      String sectionName, String sectionCode, String title, String author, String ISBN,
                      String memberName, int memberId, String contactNumber,
                      LocalDate borrowDate, LocalDate returnDate) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber);
            if (borrowDate == null || returnDate == null) throw new LibraryDataException("Borrow/Return dates cannot be null");
            this.borrowDate = borrowDate;
            this.returnDate = returnDate;
        }

        public LocalDate getBorrowDate() { return borrowDate; }
        public LocalDate getReturnDate() { return returnDate; }
    }

    // Fine Class
    class Fine extends Borrow {
        private double fineAmount;
        private int daysLate;

        public Fine(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                    String sectionName, String sectionCode, String title, String author, String ISBN,
                    String memberName, int memberId, String contactNumber,
                    LocalDate borrowDate, LocalDate returnDate,
                    double fineAmount, int daysLate) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate);
            if (fineAmount < 0 || daysLate < 0) throw new LibraryDataException("Fine or days late cannot be negative");
            this.fineAmount = fineAmount;
            this.daysLate = daysLate;
        }

        public double getFineAmount() { return fineAmount; }
        public int getDaysLate() { return daysLate; }
    }

    // Payment Class
    class Payment extends Fine {
        private LocalDate paymentDate;
        private String paymentMode;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                       String sectionName, String sectionCode, String title, String author, String ISBN,
                       String memberName, int memberId, String contactNumber,
                       LocalDate borrowDate, LocalDate returnDate,
                       double fineAmount, int daysLate,
                       LocalDate paymentDate, String paymentMode) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate);
            if (paymentDate == null || paymentMode.isEmpty()) throw new LibraryDataException("Invalid payment info");
            this.paymentDate = paymentDate;
            this.paymentMode = paymentMode;
        }

        public LocalDate getPaymentDate() { return paymentDate; }
        public String getPaymentMode() { return paymentMode; }
    }

    // Record Class
    class Record extends Payment {
        private double totalFine;

        public Record(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                      String sectionName, String sectionCode, String title, String author, String ISBN,
                      String memberName, int memberId, String contactNumber,
                      LocalDate borrowDate, LocalDate returnDate,
                      double fineAmount, int daysLate,
                      LocalDate paymentDate, String paymentMode) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
            this.totalFine = fineAmount * daysLate;
        }

        public double getTotalFine() { return totalFine; }
    }

    // Final LibraryRecord Class
    final class LibraryRecord extends Record {
        public LibraryRecord(int id, LocalDate createdDate, LocalDate updatedDate, String libraryName, String location, String phoneNumber,
                             String sectionName, String sectionCode, String title, String author, String ISBN,
                             String memberName, int memberId, String contactNumber,
                             LocalDate borrowDate, LocalDate returnDate,
                             double fineAmount, int daysLate,
                             LocalDate paymentDate, String paymentMode) throws LibraryDataException {
            super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN, memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);
        }

        public void calculateFine() {
            System.out.println("202501234: ===== LIBRARY RECORD =====");
            System.out.println("Member: " + getMemberName() + ", Book: " + getTitle() + " (ISBN: " + getISBN() + ")");
            System.out.println("Borrow Date: " + getBorrowDate() + ", Return Date: " + getReturnDate());
            System.out.println("Fine per day: " + getFineAmount() + ", Days Late: " + getDaysLate());
            System.out.println("Total Fine: " + getTotalFine());
            System.out.println("Payment Mode: " + getPaymentMode() + ", Payment Date: " + getPaymentDate());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Library Name:");
                String libraryName = sc.nextLine();
                System.out.println("Enter Location:");
                String location = sc.nextLine();
                System.out.println("Enter Phone Number (10 digits):");
                String phone = sc.nextLine();

                System.out.println("Enter Section Name:");
                String sectionName = sc.nextLine();
                System.out.println("Enter Section Code (≥3 chars):");
                String sectionCode = sc.nextLine();

                System.out.println("Enter Book Title:");
                String title = sc.nextLine();
                System.out.println("Enter Author:");
                String author = sc.nextLine();
                System.out.println("Enter ISBN (≥10 chars):");
                String ISBN = sc.nextLine();

                System.out.println("Enter Member Name:");
                String memberName = sc.nextLine();
                System.out.println("Enter Member ID (>0):");
                int memberId = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Member Contact Number:");
                String memberContact = sc.nextLine();

                System.out.println("Enter Borrow Date (YYYY-MM-DD):");
                LocalDate borrowDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Return Date (YYYY-MM-DD):");
                LocalDate returnDate = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Fine per day:");
                double fineAmount = sc.nextDouble();
                System.out.println("Enter Days Late:");
                int daysLate = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Payment Date (YYYY-MM-DD):");
                LocalDate paymentDate = LocalDate.parse(sc.nextLine());
                System.out.println("Enter Payment Mode:");
                String paymentMode = sc.nextLine();

                LibraryRecord record = new LibraryRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        libraryName, location, phone,
                        sectionName, sectionCode,
                        title, author, ISBN,
                        memberName, memberId, memberContact,
                        borrowDate, returnDate,
                        fineAmount, daysLate,
                        paymentDate, paymentMode
                );

                record.calculateFine();

            } catch (LibraryDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }

}
