/*
 * Static Members in Java:
 * Static members belong to the class rather than objects.
 *
 * Types Covered:
 * 1. Static Variable
 * 2. Static Method
 * 3. Static Initializer Block
 *    - Single-line
 *    - Multi-line
 */

public class StaticMembers {

    // STATIC VARIABLE
    // Shared among all objects
    static String collegeName = "XYZ Engineering College";

    // Non-static variable
    int studentId;
    String studentName;

    // SINGLE-LINE STATIC INITIALIZER
    static {
        System.out.println("Single-line Static Initializer Executed");
    }

    // MULTI-LINE STATIC INITIALIZER
    static {

        System.out.println("Multi-line Static Initializer Executed");

        System.out.println("College Name Initialized: " + collegeName);
    }

    // Constructor
    StaticMembers(int id, String name) {
        studentId = id;
        studentName = name;
    }

    // STATIC METHOD
    static void displayCollegeName() {

        System.out.println("College Name: " + collegeName);
    }

    // Non-static method
    void displayStudentDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }

    public static void main(String[] args) {

        // Calling static method directly using class name
        StaticMembers.displayCollegeName();

        System.out.println();

        // Creating objects
        StaticMembers obj1 =
                new StaticMembers(101, "Abhishek");

        StaticMembers obj2 =
                new StaticMembers(102, "Rahul");

        // Displaying student details
        obj1.displayStudentDetails();

        System.out.println();

        obj2.displayStudentDetails();
    }
}