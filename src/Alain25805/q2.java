package Alain25805;

import java.util.Scanner;
import java.time.LocalDate;

// Custom Exception
class SchoolDataException extends Exception {
    public SchoolDataException(String message) {
        super(message);
    }
}

// Base Entity Class
class entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public entity(int id, LocalDate createdDate, LocalDate updatedDate) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("ID must be > 0");
        if (createdDate == null || updatedDate == null) throw new SchoolDataException("Dates cannot be null");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }
}

// School Class
class School extends entity {
    private String schoolName, address, phoneNumber, email;

    public School(int id, LocalDate createdDate, LocalDate updatedDate,
                  String schoolName, String address, String phoneNumber, String email) throws SchoolDataException {
        super(id, createdDate, updatedDate);
        if (phoneNumber.length() != 10 || !email.contains("@"))
            throw new SchoolDataException("Invalid phone/email");
        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getSchoolName() { return schoolName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}

// Department Class
class DepartmentSchool extends School {
    private String departmentName, departmentCode;

    public DepartmentSchool(int id, LocalDate createdDate, LocalDate updatedDate,
                      String schoolName, String address, String phoneNumber, String email,
                      String departmentName, String departmentCode) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email);
        if (departmentCode.length() < 3) throw new SchoolDataException("Code must be >=3 chars");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentCode() { return departmentCode; }
}

// Teacher Class
class Teacher extends DepartmentSchool {
    private String teacherName, subject, teacherEmail, phone;

    public Teacher(int id, LocalDate createdDate, LocalDate updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode);
        if (!teacherEmail.contains("@") || phone.length() != 10 || subject.isEmpty())
            throw new SchoolDataException("Invalid teacher data");
        this.teacherName = teacherName;
        this.subject = subject;
        this.teacherEmail = teacherEmail;
        this.phone = phone;
    }

    public String getTeacherName() { return teacherName; }
    public String getSubject() { return subject; }
    public String getTeacherEmail() { return teacherEmail; }
    public String getPhone() { return phone; }
}

// Student Class
class Student extends Teacher {
    private String studentName, grade, contactNumber;
    private int rollNumber;

    public Student(int id, LocalDate createdDate, LocalDate updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String teacherPhone,
                   String studentName, int rollNumber, String grade, String contactNumber) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone);
        if (rollNumber <= 0 || grade.isEmpty())
            throw new SchoolDataException("Invalid student data");
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.contactNumber = contactNumber;
    }

    public String getStudentName() { return studentName; }
    public int getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public String getContactNumber() { return contactNumber; }
}

// Course Class
class Course extends Student {
    private String courseName, courseCode;
    private int creditHours;

    public Course(int id, LocalDate createdDate, LocalDate updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String teacherPhone,
                  String studentName, int rollNumber, String grade, String contactNumber,
                  String courseName, String courseCode, int creditHours) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, contactNumber);
        if (creditHours <= 0) throw new SchoolDataException("Credit hours must be >0");
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.creditHours = creditHours;
    }

    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public int getCreditHours() { return creditHours; }
}

// Exam Class
class Exam extends Course {
    private String examName;
    private int maxMarks;
    private LocalDate examDate;

    public Exam(int id, LocalDate createdDate, LocalDate updatedDate,
                String schoolName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String teacherName, String subject, String teacherEmail, String teacherPhone,
                String studentName, int rollNumber, String grade, String contactNumber,
                String courseName, String courseCode, int creditHours,
                String examName, int maxMarks, LocalDate examDate) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours);
        if (maxMarks <= 0 || examDate == null)
            throw new SchoolDataException("Invalid exam data");
        this.examName = examName;
        this.maxMarks = maxMarks;
        this.examDate = examDate;
    }

    public String getExamName() { return examName; }
    public int getMaxMarks() { return maxMarks; }
    public LocalDate getExamDate() { return examDate; }
}

// Result Class
class Result extends Exam {
    private int obtainedMarks;
    private String remarks;

    public Result(int id, LocalDate createdDate, LocalDate updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String teacherPhone,
                  String studentName, int rollNumber, String grade, String contactNumber,
                  String courseName, String courseCode, int creditHours,
                  String examName, int maxMarks, LocalDate examDate,
                  int obtainedMarks, String remarks) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours,
                examName, maxMarks, examDate);
        if (obtainedMarks < 0 || remarks.isEmpty())
            throw new SchoolDataException("Invalid result data");
        this.obtainedMarks = obtainedMarks;
        this.remarks = remarks;
    }

    public int getObtainedMarks() { return obtainedMarks; }
    public String getRemarks() { return remarks; }
}

// Fee Class
class Fee extends Result {
    private double tuitionFee, examFee, totalFee;

    public Fee(int id, LocalDate createdDate, LocalDate updatedDate,
               String schoolName, String address, String phoneNumber, String email,
               String departmentName, String departmentCode,
               String teacherName, String subject, String teacherEmail, String teacherPhone,
               String studentName, int rollNumber, String grade, String contactNumber,
               String courseName, String courseCode, int creditHours,
               String examName, int maxMarks, LocalDate examDate,
               int obtainedMarks, String remarks,
               double tuitionFee, double examFee) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours,
                examName, maxMarks, examDate, obtainedMarks, remarks);
        if (tuitionFee <= 0 || examFee <= 0) throw new SchoolDataException("Fees must be >0");
        this.tuitionFee = tuitionFee;
        this.examFee = examFee;
        this.totalFee = tuitionFee + examFee;
    }

    public double getTuitionFee() { return tuitionFee; }
    public double getExamFee() { return examFee; }
    public double getTotalFee() { return totalFee; }
}

// Final StudentRecord Class
final class StudentRecord extends Fee {
    public StudentRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                         String schoolName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String teacherName, String subject, String teacherEmail, String teacherPhone,
                         String studentName, int rollNumber, String grade, String contactNumber,
                         String courseName, String courseCode, int creditHours,
                         String examName, int maxMarks, LocalDate examDate,
                         int obtainedMarks, String remarks,
                         double tuitionFee, double examFee) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
                departmentName, departmentCode, teacherName, subject, teacherEmail, teacherPhone,
                studentName, rollNumber, grade, contactNumber, courseName, courseCode, creditHours,
                examName, maxMarks, examDate, obtainedMarks, remarks, tuitionFee, examFee);
    }

    public double calculateAverageMarks() {
        return ((double)getObtainedMarks() / getMaxMarks()) * 100;
    }

    public void printRecord() {
        System.out.println("202501234: ===== STUDENT RECORD =====");
        System.out.println("Student: " + getStudentName() + ", Roll: " + getRollNumber() + ", Grade: " + getGrade());
        System.out.println("Course: " + getCourseName() + ", Exam: " + getExamName());
        System.out.println("Marks: " + getObtainedMarks() + "/" + getMaxMarks());
        System.out.println("Average: " + calculateAverageMarks() + "%");
        System.out.println("Tuition Fee: " + getTuitionFee() + ", Exam Fee: " + getExamFee() + ", Total: " + getTotalFee());
    }
}

// Main Class
public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter Student Name:");
            String studentName = sc.nextLine();
            System.out.println("Enter Roll Number:");
            int rollNumber = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Grade:");
            String grade = sc.nextLine();
            System.out.println("Enter Contact Number:");
            String contact = sc.nextLine();
            System.out.println("Enter Obtained Marks:");
            int marks = sc.nextInt();
            System.out.println("Enter Max Marks:");
            int maxMarks = sc.nextInt();

            StudentRecord record = new StudentRecord(
                    1, LocalDate.now(), LocalDate.now(),
                    "Bright School", "123 School Rd", "0781234567", "school@example.com",
                    "Science", "SCI",
                    "Mr. John", "Physics", "john@example.com", "0789876543",
                    studentName, rollNumber, grade, contact,
                    "Physics 101", "PHY101", 3,
                    "Midterm", maxMarks, LocalDate.now(),
                    marks, "Good",
                    2000, 500
            );

            record.printRecord();

        } catch (SchoolDataException e) {
            System.out.println("25805: Error - " + e.getMessage());
        }
    }
}
