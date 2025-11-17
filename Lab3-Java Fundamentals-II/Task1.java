import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Amount (Decimal Number):");
        double amount = sc.nextDouble();
        int cents = (int) (amount * 100);
        int dollars = cents / 100;
        System.out.println("Number OF Dollars: " + dollars);
        cents = cents % 100;
        double quarters = cents / 25;
        System.out.println("Number OF Quarters: " + quarters);
        cents = cents % 25;
        double dimes = cents / 10;
        System.out.println("Number OF Dimes: " + dimes);
        cents = cents % 10;
        double nickels = cents / 5;
        System.out.println("Number OF Nickles: " + nickels);
        cents = cents % 5;
        System.out.println("Number OF Pennies: " + cents);
        sc.close();
    }
}
