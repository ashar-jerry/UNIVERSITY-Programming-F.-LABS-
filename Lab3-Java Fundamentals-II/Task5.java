import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Total Amount of Milk Produced:");
        double amount = input.nextDouble();
        double milkPerCarton = 3.78;
        int cartons = (int) (amount / milkPerCarton);
        System.out.println("Total Amount of cartons: " + cartons);
        double cost = 0.38;
        System.out.println("Cost of Producing Milk: $" + cost);
        double profitPerCarton = 0.27;
        double totalProfit = cartons * profitPerCarton;
        System.out.println("Total Profit of Milk Produced: $" + totalProfit);
        input.close();
    }
}
