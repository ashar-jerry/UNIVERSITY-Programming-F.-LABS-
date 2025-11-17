import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of pennies:");
        double pennies = sc.nextDouble();

        System.out.println("Enter the number of nickels:");
        double nickels = sc.nextDouble();

        System.out.println("Enter the number of dimes:");
        double dimes = sc.nextDouble();

        System.out.println("Enter the number of quarters:");
        double quarters = sc.nextDouble();
        double sum = pennies * 0.01 + nickels * 0.05 + dimes * 0.10 + quarters * 0.25;
        double dollar = 1.0;

        if (sum == dollar) {
            System.out.println("Congratulations! You win!");
        } else if (sum > dollar) {
            System.out.println("The amount you entered is more than one dollar.");
        } else {
            System.out.println("The amount you entered is less than one dollar.");
        }
    }
}
