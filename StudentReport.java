
import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Mathematics Marks: ");
        int maths = sc.nextInt();

        System.out.print("Enter Physics Marks: ");
        int physics = sc.nextInt();

        System.out.print("Enter Computers Marks: ");
        int computers = sc.nextInt();

        int total = maths + physics + computers;

        double percentage = (total / 300.0) * 100;

        String status;

        if (maths >= 40 && physics >= 40 && computers >= 40) {
            status = "PASS";
        } else {
            status = "FAIL";
        }

        System.out.println("\n======= STUDENT REPORT CARD =======");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Student Name: " + name);
        System.out.println("-----------------------------------");
        System.out.println("Mathematics: " + maths);
        System.out.println("Physics: " + physics);
        System.out.println("Computers: " + computers);
        System.out.println("-----------------------------------");
        System.out.println("Total Marks: " + total + "/300");
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Result: " + status);
        System.out.println("===================================");

        sc.close();
    }
}
