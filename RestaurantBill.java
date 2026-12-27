
import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter restaurant name: ");
        String restaurant = sc.nextLine();

        System.out.print("Enter total bill amount: ");
        double bill = sc.nextDouble();

        System.out.print("Enter tip percentage: ");
        double tipPercent = sc.nextDouble();

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        double tip = bill * tipPercent / 100;
        double totalBill = bill + tip;
        double perPerson = totalBill / people;

        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Restaurant: " + restaurant);
        System.out.println("Bill Amount: Rs. " + bill);
        System.out.println("Tip Amount: Rs. " + tip);
        System.out.println("Total Bill: Rs. " + totalBill);
        System.out.println("Number of People: " + people);
        System.out.println("Each Person Owes: Rs. " + perPerson);
        System.out.println("=============================");

        sc.close();
    }
}
