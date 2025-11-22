package Alain25805;
import java.util.Scanner;
import java.time.LocalDate;

public class q6 {

    // Custom Exception
    class BankDataException extends Exception {
        public BankDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws BankDataException {
            if (id <= 0) throw new BankDataException("ID must be >0");
            if (createdDate == null || updatedDate == null) throw new BankDataException("Dates cannot be null");
            this.id = id;
            this.createdDate = createdDate;
            this.updatedDate = updatedDate;
        }

        public int getId() { return id; }
        public LocalDate getCreatedDate() { return createdDate; }
        public LocalDate getUpdatedDate() { return updatedDate; }
    }

    // Bank Class
    class Bank extends Entity {
        private String bankName, branchCode, address;

        public Bank(int id, LocalDate createdDate, LocalDate updatedDate,
                    String bankName, String branchCode, String address) throws BankDataException {
            super(id, createdDate, updatedDate);
            if (branchCode.length() < 3) throw new BankDataException("Branch code must be >=3 chars");
            this.bankName = bankName;
            this.branchCode = branchCode;
            this.address = address;
        }

        public String getBankName() { return bankName; }
        public String getBranchCode() { return branchCode; }
        public String getAddress() { return address; }
    }

    // Account Class
    class Account extends Bank {
        private String accountNumber, accountType;
        private double balance;

        public Account(int id, LocalDate createdDate, LocalDate updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address);
            if (balance < 0) throw new BankDataException("Balance cannot be negative");
            this.accountNumber = accountNumber;
            this.accountType = accountType;
            this.balance = balance;
        }

        public String getAccountNumber() { return accountNumber; }
        public String getAccountType() { return accountType; }
        public double getBalance() { return balance; }
    }

    // Customer Class
    class Customer extends Account {
        private String customerName, email, phoneNumber;

        public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                        String bankName, String branchCode, String address,
                        String accountNumber, String accountType, double balance,
                        String customerName, String email, String phoneNumber) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance);
            if (!email.contains("@") || !phoneNumber.matches("\\d{10}"))
                throw new BankDataException("Invalid email or phone");
            this.customerName = customerName;
            this.email = email;
            this.phoneNumber = phoneNumber;
        }

        public String getCustomerName() { return customerName; }
        public String getEmail() { return email; }
        public String getPhoneNumber() { return phoneNumber; }
    }

    // Transaction Class
    class Transaction extends Customer {
        private String transactionId, transactionType;
        private double amount;

        public Transaction(int id, LocalDate createdDate, LocalDate updatedDate,
                           String bankName, String branchCode, String address,
                           String accountNumber, String accountType, double balance,
                           String customerName, String email, String phoneNumber,
                           String transactionId, String transactionType, double amount) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber);
            if (amount <= 0) throw new BankDataException("Transaction amount must be >0");
            this.transactionId = transactionId;
            this.transactionType = transactionType;
            this.amount = amount;
        }

        public String getTransactionId() { return transactionId; }
        public String getTransactionType() { return transactionType; }
        public double getAmount() { return amount; }
    }

    // Deposit Class
    class Deposit extends Transaction {
        private double depositAmount;
        private LocalDate depositDate;

        public Deposit(int id, LocalDate createdDate, LocalDate updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance,
                       String customerName, String email, String phoneNumber,
                       String transactionId, String transactionType, double amount,
                       double depositAmount, LocalDate depositDate) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount);
            if (depositAmount <= 0 || depositDate == null) throw new BankDataException("Invalid deposit");
            this.depositAmount = depositAmount;
            this.depositDate = depositDate;
        }

        public double getDepositAmount() { return depositAmount; }
        public LocalDate getDepositDate() { return depositDate; }
    }

    // Withdrawal Class
    class Withdrawal extends Deposit {
        private double withdrawalAmount;
        private LocalDate withdrawalDate;

        public Withdrawal(int id, LocalDate createdDate, LocalDate updatedDate,
                          String bankName, String branchCode, String address,
                          String accountNumber, String accountType, double balance,
                          String customerName, String email, String phoneNumber,
                          String transactionId, String transactionType, double amount,
                          double depositAmount, LocalDate depositDate,
                          double withdrawalAmount, LocalDate withdrawalDate) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate);
            if (withdrawalAmount <= 0 || withdrawalDate == null) throw new BankDataException("Invalid withdrawal");
            this.withdrawalAmount = withdrawalAmount;
            this.withdrawalDate = withdrawalDate;
        }

        public double getWithdrawalAmount() { return withdrawalAmount; }
        public LocalDate getWithdrawalDate() { return withdrawalDate; }
    }

    // Loan Class
    class Loan extends Withdrawal {
        private double loanAmount, interestRate, duration;

        public Loan(int id, LocalDate createdDate, LocalDate updatedDate,
                    String bankName, String branchCode, String address,
                    String accountNumber, String accountType, double balance,
                    String customerName, String email, String phoneNumber,
                    String transactionId, String transactionType, double amount,
                    double depositAmount, LocalDate depositDate,
                    double withdrawalAmount, LocalDate withdrawalDate,
                    double loanAmount, double interestRate, double duration) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate, withdrawalAmount, withdrawalDate);
            if (loanAmount <= 0 || interestRate <= 0 || duration <= 0) throw new BankDataException("Invalid loan details");
            this.loanAmount = loanAmount;
            this.interestRate = interestRate;
            this.duration = duration;
        }

        public double getLoanAmount() { return loanAmount; }
        public double getInterestRate() { return interestRate; }
        public double getDuration() { return duration; }
    }

    // Payment Class
    class Payment extends Loan {
        private double paymentAmount;
        private LocalDate paymentDate;

        public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                       String bankName, String branchCode, String address,
                       String accountNumber, String accountType, double balance,
                       String customerName, String email, String phoneNumber,
                       String transactionId, String transactionType, double amount,
                       double depositAmount, LocalDate depositDate,
                       double withdrawalAmount, LocalDate withdrawalDate,
                       double loanAmount, double interestRate, double duration,
                       double paymentAmount, LocalDate paymentDate) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate, withdrawalAmount, withdrawalDate, loanAmount, interestRate, duration);
            if (paymentAmount <= 0 || paymentDate == null) throw new BankDataException("Invalid payment");
            this.paymentAmount = paymentAmount;
            this.paymentDate = paymentDate;
        }

        public double getPaymentAmount() { return paymentAmount; }
        public LocalDate getPaymentDate() { return paymentDate; }
    }

    // Final AccountRecord Class
    final class AccountRecord extends Payment {
        public AccountRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                             String bankName, String branchCode, String address,
                             String accountNumber, String accountType, double balance,
                             String customerName, String email, String phoneNumber,
                             String transactionId, String transactionType, double amount,
                             double depositAmount, LocalDate depositDate,
                             double withdrawalAmount, LocalDate withdrawalDate,
                             double loanAmount, double interestRate, double duration,
                             double paymentAmount, LocalDate paymentDate) throws BankDataException {
            super(id, createdDate, updatedDate, bankName, branchCode, address, accountNumber, accountType, balance, customerName, email, phoneNumber, transactionId, transactionType, amount, depositAmount, depositDate, withdrawalAmount, withdrawalDate, loanAmount, interestRate, duration, paymentAmount, paymentDate);
        }

        public void calculateInterest() {
            double interest = getLoanAmount() * getInterestRate() * getDuration() / 100;
            System.out.println("202501234: ===== BANK ACCOUNT RECORD =====");
            System.out.println("Customer: " + getCustomerName() + ", Account: " + getAccountNumber());
            System.out.println("Loan Amount: " + getLoanAmount() + ", Interest Rate: " + getInterestRate() + "%, Duration: " + getDuration() + " years");
            System.out.println("Interest to be Paid: " + interest);
            System.out.println("Payment Amount: " + getPaymentAmount() + ", Payment Date: " + getPaymentDate());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            try {
                System.out.println("Enter Bank Name:");
                String bankName = sc.nextLine();
                System.out.println("Enter Branch Code (≥3 chars):");
                String branchCode = sc.nextLine();
                System.out.println("Enter Bank Address:");
                String address = sc.nextLine();

                System.out.println("Enter Account Number:");
                String accountNumber = sc.nextLine();
                System.out.println("Enter Account Type:");
                String accountType = sc.nextLine();
                System.out.println("Enter Account Balance:");
                double balance = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Customer Name:");
                String customerName = sc.nextLine();
                System.out.println("Enter Customer Email:");
                String email = sc.nextLine();
                System.out.println("Enter Customer Phone (10 digits):");
                String phone = sc.nextLine();

                System.out.println("Enter Transaction ID:");
                String transactionId = sc.nextLine();
                System.out.println("Enter Transaction Type:");
                String transactionType = sc.nextLine();
                System.out.println("Enter Transaction Amount:");
                double transactionAmount = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Deposit Amount:");
                double depositAmount = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter Deposit Date (YYYY-MM-DD):");
                LocalDate depositDate = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Withdrawal Amount:");
                double withdrawalAmount = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter Withdrawal Date (YYYY-MM-DD):");
                LocalDate withdrawalDate = LocalDate.parse(sc.nextLine());

                System.out.println("Enter Loan Amount:");
                double loanAmount = sc.nextDouble();
                System.out.println("Enter Interest Rate (%):");
                double interestRate = sc.nextDouble();
                System.out.println("Enter Loan Duration (years):");
                double duration = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Payment Amount:");
                double paymentAmount = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter Payment Date (YYYY-MM-DD):");
                LocalDate paymentDate = LocalDate.parse(sc.nextLine());

                AccountRecord record = new AccountRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        bankName, branchCode, address,
                        accountNumber, accountType, balance,
                        customerName, email, phone,
                        transactionId, transactionType, transactionAmount,
                        depositAmount, depositDate,
                        withdrawalAmount, withdrawalDate,
                        loanAmount, interestRate, duration,
                        paymentAmount, paymentDate
                );

                record.calculateInterest();

            } catch (BankDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check your entries.");
            }
        }
    }

}
