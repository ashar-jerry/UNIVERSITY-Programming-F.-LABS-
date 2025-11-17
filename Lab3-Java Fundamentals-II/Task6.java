import java.util.Scanner;
public class Task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter hourly wage: ");
        int hourlyWage = input.nextInt();

        System.out.print("Enter hours worked per day: ");
        int dailyHours = input.nextInt();

        int totalHours = 5 * 7 * dailyHours; 
        int grossPay = totalHours * hourlyWage;
        System.out.println("Gross Pay: $" + grossPay);

        int taxAmount = grossPay * 14 / 100;
        int netPay = grossPay - taxAmount;
        System.out.println("Net Pay after Taxes: $" + netPay);

        int clothingExpenses = netPay * 1 / 10;
        System.out.println("Clothing & Accessories Expenses: $" + clothingExpenses);

        int suppliesExpenses = netPay * 1 / 100;
        System.out.println("School Supplies Expenses: $" + suppliesExpenses);

        netPay = netPay - suppliesExpenses;
        int personalSaving = netPay * 25 / 100;
        System.out.println("Personal Saving: $" + personalSaving);

        int parentsContribution = personalSaving * 50 / 100;
        System.out.println("Parents Contribution to Saving: $" + parentsContribution);

        int totalSaving = personalSaving + parentsContribution;
        System.out.println("Total Saving: $" + totalSaving);
        input.close();
    }
}
