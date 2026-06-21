import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        System.out.println("Enter First name: ");
        String firstName = new Scanner(System.in).next();

        System.out.println("Enter Last name: ");
        String lastName = new Scanner(System.in).next();

        System.out.println("Enter Student ID: ");
        String studentID = new Scanner(System.in).next();

        System.out.println("Enter Student age: ");
        int age = new Scanner(System.in).nextInt();

        System.out.println("Enter Student gender (M/F): ");
        char gender = new Scanner(System.in).next().charAt(0);

        System.out.println("Enter Student Department: ");
        String department = new Scanner(System.in).next();

        System.out.println("Enter Student Level: ");
        int level = new Scanner(System.in).nextInt();

        System.out.println("Enter Student GPA: ");
        double gpa = new Scanner(System.in).nextDouble();

        String adultStatus = (age >= 18) ? "Yes" : "No";


        String academicClass;
        if (gpa >= 3.5 && gpa >= 4.0) {
            academicClass = "First Class";
        }
        else if (gpa >= 3.0 && gpa >= 3.5) {
            academicClass = "Second Class Upper";
        }
        else if (gpa >= 2.5 && gpa >= 3.0) {
            academicClass = "Second Class Lower";
        }
        else {
            academicClass = "Pass";
        }


        //------Display Student Profile------
        System.out.println("\n======STUDENT PROFILE======");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Student age: " + age);
        System.out.println("Student gender: " + gender);
        System.out.println("Student Department: " + department);
        System.out.println("Student Level: " + level);
        System.out.println("Student GPA: " + gpa);
        System.out.println();
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("==============================");



    }

}
