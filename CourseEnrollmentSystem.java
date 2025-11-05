package javaprograms;

import java.util.*;
class Course {
private String courseCode;
private String title;
private Instructor instructor;
private int capacity;
private int enrolledCount;
public Course(String courseCode, String title, Instructor instructor, int capacity) {
this.courseCode = courseCode;
this.title = title;
this.instructor = instructor;
this.capacity = capacity;
this.enrolledCount = 0;
}

public String getCourseCode() { return courseCode; }
public String getTitle() { return title; }
public Instructor getInstructor() { return instructor; }
public int getCapacity() { return capacity; }
public int getEnrolledCount() { return enrolledCount; }
public boolean isAvailable() { return enrolledCount < capacity; }
public boolean enrollStudent() {
if (isAvailable()) { enrolledCount++; return true;
}
return false;
}
public void updateCapacity(int newCapacity) {
if(newCapacity >= enrolledCount)
 
this.capacity = newCapacity;
}
public String toString() {
return String.format("%s - %s (Instructor: %s), Capacity: %d, Enrolled: %d", courseCode, title, instructor.getName(), capacity, enrolledCount);
}
}
class Instructor {
private int id;
private String name;
public Instructor(int id, String name) {
this.id = id;
this.name = name;
}
public int getId() { return id; }
public String getName() { return name; }
}
class Student {
private int id;
private String name;
private static int idCounter = 1;
public Student(String name) {
this.id = idCounter++;
this.name = name;
}
public int getId() { return id; }
public String getName() { return name; }
public double getFeeDiscount() { return 0.0; } // No discount by default
public String toString() {
return String.format("ID: %d, Name: %s", id, name);
}
}
 
class PremiumStudent extends Student {
public PremiumStudent(String name) {
super(name);
}
@Override
public double getFeeDiscount() {
return 0.20;
}
}
class Enrollment {
private Student student; private Course course; private boolean paid;

public Enrollment(Student student, Course course) {
this.student = student; this.course = course; this.paid = false;
}
public Student getStudent() { return student; } public Course getCourse() { return course; } public boolean isPaid() { return paid; }
public void makePayment() { this.paid = true; }
}
class Payment {
private Enrollment enrollment;
private double amountPaid;
private Date paymentDate;
public Payment(Enrollment enrollment, double amountPaid) {
this.enrollment = enrollment;
this.amountPaid = amountPaid;
this.paymentDate = new Date();
 
}
public String generateReceipt() {
return String.format(
"----- Course Enrollment Receipt	\n" +
"Student: %s\nCourse: %s\nPayment Date: %s\nAmount Paid: ₹%.2f\n----------------- ",
enrollment.getStudent().getName(), enrollment.getCourse().getTitle(), paymentDate.toString(), amountPaid
);
}
}
public class CourseEnrollmentSystem {
private static Scanner scanner = new Scanner(System.in); private static List<Course> courses = new ArrayList<>(); private static List<Student> students = new ArrayList<>();
private static List<Enrollment> enrollments = new ArrayList<>();
public static void main(String[] args) {
Instructor inst1 = new Instructor(1, "Dr. Smith"); Instructor inst2 = new Instructor(2, "Prof. Johnson"); boolean exit = false;
System.out.println("=== Welcome to the Course Enrollment System ===");
while (!exit) { System.out.println("\nMenu Options:"); System.out.println("1. Add Course"); System.out.println("2. Add Student");
System.out.println("3. Enroll in Course"); System.out.println("4. Make Payment"); System.out.println("5. Display Courses"); System.out.println("6. Exit"); System.out.print("Choose an option: ");
 
int option = readInt();
switch (option) {
case 1 -> addCourse(inst1, inst2);
case 2 -> addStudent(); case 3 -> enrollInCourse(); case 4 -> makePayment(); case 5 -> displayCourses(); case 6 -> {
exit = true;
System.out.println("Exiting system. Goodbye!");
}
default -> System.out.println("Invalid option, please try again.");
}
}
}
private static void addCourse(Instructor inst1, Instructor inst2) { System.out.print("Enter course code: ");
String code = scanner.nextLine().trim(); System.out.print("Enter course title: "); String title = scanner.nextLine().trim(); System.out.println("Select instructor:"); System.out.println("1. " + inst1.getName()); System.out.println("2. " + inst2.getName()); System.out.print("Choice: ");
int instrChoice = readInt();
Instructor selectedInstructor = (instrChoice == 1) ? inst1 : inst2; System.out.print("Enter course capacity: ");
int capacity = readInt();
Course course = new Course(code, title, selectedInstructor, capacity);
courses.add(course);
System.out.println("Course added successfully.");
}
 
private static void addStudent() { System.out.print("Enter student name: "); String name = scanner.nextLine().trim();
System.out.println("Is this a premium student? (yes/no): "); String prem = scanner.nextLine().trim().toLowerCase();
Student student = prem.equals("yes") ? new PremiumStudent(name) : new
Student(name);
students.add(student);
System.out.println("Student added: " + student);
}

private static void enrollInCourse() {
if (students.isEmpty()) {
System.out.println("No students available. Add students first.");
return;
}
if (courses.isEmpty()) {
System.out.println("No courses available. Add courses first.");
return;
}

System.out.println("Select student by ID:");
for (Student s : students) { System.out.println(s.getId() + ": " + s.getName());
}
System.out.print("Enter Student Id: ");
int studentId = readInt();
Student student = findStudentById(studentId);
if (student == null) { System.out.println("Invalid student ID."); return;
}
 
System.out.println("Select course by course code:");
for (Course c : courses) {
System.out.println(c.getCourseCode() + ": " + c.getTitle() + " (Available: " + (c.isAvailable() ? "Yes" : "No") + ")");
}
System.out.print("Enter Course Code: "); String courseCode = scanner.nextLine().trim();
Course course = findCourseByCode(courseCode);
if (course == null) { System.out.println("Invalid course code."); return;
}
if (!course.isAvailable()) { System.out.println("Selected course is full."); return;
}

Enrollment enrollment = new Enrollment(student, course);
enrollments.add(enrollment); course.enrollStudent();
System.out.println("Enrollment created for student " + student.getName() + " in course " + course.getTitle() + ". Payment pending.");
}
private static void makePayment() {
if (enrollments.isEmpty()) { System.out.println("No enrollments found."); return;
}
System.out.println("Pending enrollments (payment required):"); List<Enrollment> pending = new ArrayList<>();
for (Enrollment e : enrollments) {
 
if (!e.isPaid()) { pending.add(e);
System.out.printf("Student ID: %d, Name: %s, Course: %s\n", e.getStudent().getId(), e.getStudent().getName(), e.getCourse().getTitle());
}
}
if (pending.isEmpty()) { System.out.println("No pending payments."); return;
}
System.out.print("Enter student ID to pay for: ");
int studentId = readInt(); Enrollment enrollmentToPay = null; for (Enrollment e : pending) {
if (e.getStudent().getId() == studentId) { enrollmentToPay = e;
break;
}
}
if (enrollmentToPay == null) {
System.out.println("No pending enrollment found for provided student ID.");
return;
}
double baseFee = 1000.0; // Base fee per course in INR
double discount = enrollmentToPay.getStudent().getFeeDiscount();
double finalFee = baseFee * (1 - discount);
System.out.printf("Course base fee: ₹%.2f\n", baseFee);
if (discount > 0) {
System.out.printf("Premium student discount applied: %.0f%%\n", discount * 100);
}
System.out.printf("Total amount to pay: ₹%.2f\n", finalFee); System.out.print("Confirm payment? (yes/no): ");
 
String confirm = scanner.nextLine().trim().toLowerCase();
if (confirm.equals("yes")) { enrollmentToPay.makePayment();
Payment payment = new Payment(enrollmentToPay, finalFee); System.out.println("Payment successful."); System.out.println(payment.generateReceipt());
} else {
System.out.println("Payment cancelled.");
}
}

private static void displayCourses() {
if (courses.isEmpty()) { System.out.println("No courses available."); return;
}
System.out.println("Available courses:");
for (Course course : courses) { System.out.println(course);
}
}
private static Student findStudentById(int id) {
for (Student s : students) {
if (s.getId() == id)
return s;
}
return null;
}
private static Course findCourseByCode(String code) {
for (Course c : courses) {
if (c.getCourseCode().equalsIgnoreCase(code))
return c;
 
}
return null;
}
private static int readInt() {
while (true) {
try {
String input = scanner.nextLine();
return Integer.parseInt(input.trim());
} catch (NumberFormatException e) {
System.out.print("Invalid input. Please enter a valid number: ");
}
}
}
}
