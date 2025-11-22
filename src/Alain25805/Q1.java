package Alain25805;

import java.util.Scanner;
import java.time.LocalDate;

// Custom Exception
class HospitalDataException extends Exception {
    public HospitalDataException(String message) {
        super(message);
    }
}

// Base Entity Class
class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws HospitalDataException {
        if (id <= 0) throw new HospitalDataException("ID must be > 0");
        if (createdDate == null || updatedDate == null) throw new HospitalDataException("Dates cannot be null");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }
}

// Hospital Class
class Hospital extends Entity {
    private String hospitalName, address, phoneNumber, email;

    public Hospital(int id, LocalDate createdDate, LocalDate updatedDate,
                    String hospitalName, String address, String phoneNumber, String email) throws HospitalDataException {
        super(id, createdDate, updatedDate);
        if (phoneNumber.length() != 10) throw new HospitalDataException("Phone must be 10 digits");
        if (!email.contains("@")) throw new HospitalDataException("Invalid email format");
        this.hospitalName = hospitalName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getHospitalName() { return hospitalName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}

// Department Class
class Department extends Hospital {
    private String departmentName, departmentCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String hospitalName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
        if (departmentCode.length() < 3) throw new HospitalDataException("Code must be >= 3 chars");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentCode() { return departmentCode; }
}

// Doctor Class
class Doctor extends Department {
    private String doctorName, specialization, doctorEmail, phone;

    public Doctor(int id, LocalDate createdDate, LocalDate updatedDate,
                  String hospitalName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String doctorName, String specialization, String doctorEmail, String phone) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
        if (!doctorEmail.contains("@") || phone.length() != 10 || specialization.isEmpty())
            throw new HospitalDataException("Invalid doctor data");
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.doctorEmail = doctorEmail;
        this.phone = phone;
    }

    public String getDoctorName() { return doctorName; }
    public String getSpecialization() { return specialization; }
    public String getDoctorEmail() { return doctorEmail; }
    public String getPhone() { return phone; }
}

// Nurse Class
class Nurse extends Doctor {
    private String nurseName, shift;
    private int yearsOfExperience;

    public Nurse(int id, LocalDate createdDate, LocalDate updatedDate,
                 String hospitalName, String address, String phoneNumber, String email,
                 String departmentName, String departmentCode,
                 String doctorName, String specialization, String doctorEmail, String doctorPhone,
                 String nurseName, String shift, int yearsOfExperience) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone);
        if (!shift.equalsIgnoreCase("Day") && !shift.equalsIgnoreCase("Night") || yearsOfExperience < 0)
            throw new HospitalDataException("Invalid nurse data");
        this.nurseName = nurseName;
        this.shift = shift;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getNurseName() { return nurseName; }
    public String getShift() { return shift; }
    public int getYearsOfExperience() { return yearsOfExperience; }
}

// Patient Class
class Patient extends Nurse {
    private String patientName, gender, contactNumber;
    private int age;

    public Patient(int id, LocalDate createdDate, LocalDate updatedDate,
                   String hospitalName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String doctorName, String specialization, String doctorEmail, String doctorPhone,
                   String nurseName, String shift, int yearsOfExperience,
                   String patientName, int age, String gender, String contactNumber) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience);
        if (age <= 0 || (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other")))
            throw new HospitalDataException("Invalid patient data");
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }

    public String getPatientName() { return patientName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContactNumber() { return contactNumber; }
}

// Admission Class
class Admission extends Patient {
    private LocalDate admissionDate;
    private int roomNumber;
    private double roomCharges;

    public Admission(int id, LocalDate createdDate, LocalDate updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String doctorPhone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     LocalDate admissionDate, int roomNumber, double roomCharges) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber);
        if (roomCharges <= 0 || admissionDate == null) throw new HospitalDataException("Invalid admission data");
        this.admissionDate = admissionDate;
        this.roomNumber = roomNumber;
        this.roomCharges = roomCharges;
    }

    public LocalDate getAdmissionDate() { return admissionDate; }
    public int getRoomNumber() { return roomNumber; }
    public double getRoomCharges() { return roomCharges; }
}

// Treatment Class
class Treatment extends Admission {
    private String diagnosis, treatmentGiven;
    private double treatmentCost;

    public Treatment(int id, LocalDate createdDate, LocalDate updatedDate,
                     String hospitalName, String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization, String doctorEmail, String doctorPhone,
                     String nurseName, String shift, int yearsOfExperience,
                     String patientName, int age, String gender, String contactNumber,
                     LocalDate admissionDate, int roomNumber, double roomCharges,
                     String diagnosis, String treatmentGiven, double treatmentCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges);
        if (diagnosis.isEmpty() || treatmentGiven.isEmpty() || treatmentCost <= 0)
            throw new HospitalDataException("Invalid treatment data");
        this.diagnosis = diagnosis;
        this.treatmentGiven = treatmentGiven;
        this.treatmentCost = treatmentCost;
    }

    public String getDiagnosis() { return diagnosis; }
    public String getTreatmentGiven() { return treatmentGiven; }
    public double getTreatmentCost() { return treatmentCost; }
}

// Bill Class
class Bill extends Treatment {
    private double doctorFee, medicineCost, totalBill;

    public Bill(int id, LocalDate createdDate, LocalDate updatedDate,
                String hospitalName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String doctorName, String specialization, String doctorEmail, String doctorPhone,
                String nurseName, String shift, int yearsOfExperience,
                String patientName, int age, String gender, String contactNumber,
                LocalDate admissionDate, int roomNumber, double roomCharges,
                String diagnosis, String treatmentGiven, double treatmentCost,
                double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost);
        if (doctorFee <= 0 || medicineCost <= 0) throw new HospitalDataException("Fees must be > 0");
        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
        this.totalBill = getRoomCharges() + getTreatmentCost() + doctorFee + medicineCost;
    }

    public double getDoctorFee() { return doctorFee; }
    public double getMedicineCost() { return medicineCost; }
    public double getTotalBill() { return totalBill; }
}

// Final HospitalRecord Class
final class HospitalRecord extends Bill {
    public HospitalRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                          String hospitalName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode,
                          String doctorName, String specialization, String doctorEmail, String doctorPhone,
                          String nurseName, String shift, int yearsOfExperience,
                          String patientName, int age, String gender, String contactNumber,
                          LocalDate admissionDate, int roomNumber, double roomCharges,
                          String diagnosis, String treatmentGiven, double treatmentCost,
                          double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
                departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone,
                nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber,
                admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost,
                doctorFee, medicineCost);
    }

    public void generateBill() {
        System.out.println("202501234: ===== HOSPITAL BILL =====");
        System.out.println("Patient: " + getPatientName() + ", Age: " + getAge() + ", Gender: " + getGender());
        System.out.println("Hospital: " + getHospitalName() + ", Dept: " + getDepartmentName());
        System.out.println("Room Charges: " + getRoomCharges());
        System.out.println("Treatment Cost: " + getTreatmentCost());
        System.out.println("Doctor Fee: " + getDoctorFee());
        System.out.println("Medicine Cost: " + getMedicineCost());
        System.out.println("Total Bill: " + getTotalBill());
    }
}

// Main Class
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter Patient Name:");
            String patientName = sc.nextLine();
            System.out.println("Enter Age:");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Gender (Male/Female/Other):");
            String gender = sc.nextLine();
            System.out.println("Enter Contact Number:");
            String contact = sc.nextLine();

            // For simplicity, static data for other fields
            HospitalRecord record = new HospitalRecord(
                    1, LocalDate.now(), LocalDate.now(),
                    "City Hospital", "123 Main St", "0781234567", "hospital@example.com",
                    "General", "GEN",
                    "Dr. Smith", "Cardiology", "dr.smith@example.com", "0789876543",
                    "Nurse Joy", "Day", 5,
                    patientName, age, gender, contact,
                    LocalDate.now(), 101, 5000,
                    "Heart Checkup", "Medication", 2000,
                    1500, 500
            );

            record.generateBill();

        } catch (HospitalDataException e) {
            System.out.println("25805: Error - " + e.getMessage());
        }
    }
}
