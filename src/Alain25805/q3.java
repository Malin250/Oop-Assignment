package Alain25805;
import java.util.Scanner;
import java.time.LocalDate;

public class q3 {

    // Custom Exception
    class PayrollDataException extends Exception {
        public PayrollDataException(String message) {
            super(message);
        }
    }

    // Base Entity Class
    class Entity {
        private int id;
        private LocalDate createdDate;
        private LocalDate updatedDate;

        public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws PayrollDataException {
            if (id <= 0) throw new PayrollDataException("ID must be > 0");
            if (createdDate == null || updatedDate == null) throw new PayrollDataException("Dates cannot be null");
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
        private String companyName, address, phoneNumber, email;

        public Company(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber, String email) throws PayrollDataException {
            super(id, createdDate, updatedDate);
            if (phoneNumber.length() != 10 || !email.contains("@"))
                throw new PayrollDataException("Invalid phone/email");
            this.companyName = companyName;
            this.address = address;
            this.phoneNumber = phoneNumber;
            this.email = email;
        }

        public String getCompanyName() { return companyName; }
        public String getAddress() { return address; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getEmail() { return email; }
    }

    // Department Class
    class Department extends Company {
        private String departmentName, departmentCode;

        public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                          String companyName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email);
            if (departmentCode.length() < 3) throw new PayrollDataException("Department code must be >=3 chars");
            this.departmentName = departmentName;
            this.departmentCode = departmentCode;
        }

        public String getDepartmentName() { return departmentName; }
        public String getDepartmentCode() { return departmentCode; }
    }

    // Manager Class
    class Manager extends Department {
        private String managerName, managerEmail, phone;

        public Manager(int id, LocalDate createdDate, LocalDate updatedDate,
                       String companyName, String address, String phoneNumber, String email,
                       String departmentName, String departmentCode,
                       String managerName, String managerEmail, String phone) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);
            if (!managerEmail.contains("@") || phone.length() != 10)
                throw new PayrollDataException("Invalid manager data");
            this.managerName = managerName;
            this.managerEmail = managerEmail;
            this.phone = phone;
        }

        public String getManagerName() { return managerName; }
        public String getManagerEmail() { return managerEmail; }
        public String getPhone() { return phone; }
    }

    // Employee Class
    class Employee extends Manager {
        private String employeeName, designation, contactNumber;
        private int employeeId;

        public Employee(int id, LocalDate createdDate, LocalDate updatedDate,
                        String companyName, String address, String phoneNumber, String email,
                        String departmentName, String departmentCode,
                        String managerName, String managerEmail, String managerPhone,
                        String employeeName, int employeeId, String designation, String contactNumber) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode, managerName, managerEmail, managerPhone);
            if (employeeId <= 0 || contactNumber.length() != 10)
                throw new PayrollDataException("Invalid employee data");
            this.employeeName = employeeName;
            this.employeeId = employeeId;
            this.designation = designation;
            this.contactNumber = contactNumber;
        }

        public String getEmployeeName() { return employeeName; }
        public int getEmployeeId() { return employeeId; }
        public String getDesignation() { return designation; }
        public String getContactNumber() { return contactNumber; }
    }

    // Attendance Class
    class Attendance extends Employee {
        private int totalDays, presentDays, leaveDays;

        public Attendance(int id, LocalDate createdDate, LocalDate updatedDate,
                          String companyName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode,
                          String managerName, String managerEmail, String managerPhone,
                          String employeeName, int employeeId, String designation, String contactNumber,
                          int totalDays, int presentDays, int leaveDays) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode,
                    managerName, managerEmail, managerPhone, employeeName, employeeId, designation, contactNumber);
            if (totalDays < 0 || presentDays < 0 || leaveDays < 0 || presentDays > totalDays)
                throw new PayrollDataException("Invalid attendance data");
            this.totalDays = totalDays;
            this.presentDays = presentDays;
            this.leaveDays = leaveDays;
        }

        public int getTotalDays() { return totalDays; }
        public int getPresentDays() { return presentDays; }
        public int getLeaveDays() { return leaveDays; }
    }

    // Allowance Class
    class Allowance extends Attendance {
        private double housingAllowance, transportAllowance;

        public Allowance(int id, LocalDate createdDate, LocalDate updatedDate,
                         String companyName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String managerName, String managerEmail, String managerPhone,
                         String employeeName, int employeeId, String designation, String contactNumber,
                         int totalDays, int presentDays, int leaveDays,
                         double housingAllowance, double transportAllowance) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode,
                    managerName, managerEmail, managerPhone, employeeName, employeeId, designation, contactNumber,
                    totalDays, presentDays, leaveDays);
            if (housingAllowance < 0 || transportAllowance < 0)
                throw new PayrollDataException("Allowances must be >=0");
            this.housingAllowance = housingAllowance;
            this.transportAllowance = transportAllowance;
        }

        public double getHousingAllowance() { return housingAllowance; }
        public double getTransportAllowance() { return transportAllowance; }
    }

    // Deduction Class
    class Deduction extends Allowance {
        private double taxDeduction, loanDeduction;

        public Deduction(int id, LocalDate createdDate, LocalDate updatedDate,
                         String companyName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String managerName, String managerEmail, String managerPhone,
                         String employeeName, int employeeId, String designation, String contactNumber,
                         int totalDays, int presentDays, int leaveDays,
                         double housingAllowance, double transportAllowance,
                         double taxDeduction, double loanDeduction) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode,
                    managerName, managerEmail, managerPhone, employeeName, employeeId, designation, contactNumber,
                    totalDays, presentDays, leaveDays, housingAllowance, transportAllowance);
            if (taxDeduction < 0 || loanDeduction < 0)
                throw new PayrollDataException("Deductions must be >=0");
            this.taxDeduction = taxDeduction;
            this.loanDeduction = loanDeduction;
        }

        public double getTaxDeduction() { return taxDeduction; }
        public double getLoanDeduction() { return loanDeduction; }
    }

    // Salary Class
    class Salary extends Deduction {
        private double basicSalary, grossSalary, netSalary;

        public Salary(int id, LocalDate createdDate, LocalDate updatedDate,
                      String companyName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode,
                      String managerName, String managerEmail, String managerPhone,
                      String employeeName, int employeeId, String designation, String contactNumber,
                      int totalDays, int presentDays, int leaveDays,
                      double housingAllowance, double transportAllowance,
                      double taxDeduction, double loanDeduction,
                      double basicSalary) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode,
                    managerName, managerEmail, managerPhone, employeeName, employeeId, designation, contactNumber,
                    totalDays, presentDays, leaveDays, housingAllowance, transportAllowance, taxDeduction, loanDeduction);
            if (basicSalary <= 0) throw new PayrollDataException("Basic salary must be >0");
            this.basicSalary = basicSalary;
            this.grossSalary = basicSalary + getHousingAllowance() + getTransportAllowance();
            this.netSalary = grossSalary - getTaxDeduction() - getLoanDeduction();
        }

        public double getBasicSalary() { return basicSalary; }
        public double getGrossSalary() { return grossSalary; }
        public double getNetSalary() { return netSalary; }
    }

    // Final PayrollRecord Class
    final class PayrollRecord extends Salary {
        public PayrollRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                             String companyName, String address, String phoneNumber, String email,
                             String departmentName, String departmentCode,
                             String managerName, String managerEmail, String managerPhone,
                             String employeeName, int employeeId, String designation, String contactNumber,
                             int totalDays, int presentDays, int leaveDays,
                             double housingAllowance, double transportAllowance,
                             double taxDeduction, double loanDeduction,
                             double basicSalary) throws PayrollDataException {
            super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
                    departmentName, departmentCode, managerName, managerEmail, managerPhone,
                    employeeName, employeeId, designation, contactNumber,
                    totalDays, presentDays, leaveDays, housingAllowance, transportAllowance, taxDeduction, loanDeduction, basicSalary);
        }

        public void printPayroll() {
            System.out.println("202501234: ===== PAYROLL RECORD =====");
            System.out.println("Employee: " + getEmployeeName() + ", ID: " + getEmployeeId() + ", Designation: " + getDesignation());
            System.out.println("Basic Salary: " + getBasicSalary());
            System.out.println("Gross Salary: " + getGrossSalary());
            System.out.println("Net Salary: " + getNetSalary());
        }
    }

    // Main Class
    public class Main {
        public void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            try {
                System.out.println("Enter Employee Name:");
                String name = sc.nextLine();

                System.out.println("Enter Employee ID:");
                int empId = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.println("Enter Designation:");
                String designation = sc.nextLine();

                System.out.println("Enter Contact Number (10 digits):");
                String contact = sc.nextLine();

                System.out.println("Enter Basic Salary:");
                double basicSalary = sc.nextDouble();

                System.out.println("Enter Total Days in Month:");
                int totalDays = sc.nextInt();

                System.out.println("Enter Present Days:");
                int presentDays = sc.nextInt();

                System.out.println("Enter Leave Days:");
                int leaveDays = sc.nextInt();

                System.out.println("Enter Housing Allowance:");
                double housingAllowance = sc.nextDouble();

                System.out.println("Enter Transport Allowance:");
                double transportAllowance = sc.nextDouble();

                System.out.println("Enter Tax Deduction:");
                double taxDeduction = sc.nextDouble();

                System.out.println("Enter Loan Deduction:");
                double loanDeduction = sc.nextDouble();

                // Create PayrollRecord object
                PayrollRecord record = new PayrollRecord(
                        1, LocalDate.now(), LocalDate.now(),
                        "TechCorp", "123 Business St", "0781234567", "info@techcorp.com",
                        "IT", "IT01",
                        "Jane Doe", "jane@techcorp.com", "0789876543",
                        name, empId, designation, contact,
                        totalDays, presentDays, leaveDays,
                        housingAllowance, transportAllowance,
                        taxDeduction, loanDeduction,
                        basicSalary
                );

                record.printPayroll();

            } catch (PayrollDataException e) {
                System.out.println("25805: Error - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("25805: Invalid input. Please check and try again.");
            }
        }
    }

}
