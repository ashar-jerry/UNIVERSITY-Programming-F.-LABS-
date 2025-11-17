import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        final int SECRET = 11;
        final double RATE = 12.50;

        System.out.println("Enter First Number:");
        int num1 = console.nextInt();
        System.out.println("Enter Second Number:");
        int num2 = console.nextInt();
        System.out.println("Value of num1: " + num1);
        System.out.println("Value of num2: " + num2);
        int newNum = num1 * 2 + num2;
        System.out.println("Value of newNum: " + newNum);
        newNum = newNum + SECRET;
        System.out.println("Updated Value of newNum: " + newNum);
        console.nextLine();
        System.out.println("Enter Last Name:");
        String name = console.nextLine();
        System.out.println("Enter a Decimal Number Between 0 and 70: ");
        double hoursWorked = console.nextDouble();
        double wages = RATE * hoursWorked;
        System.out.println("Name: " + name);
        System.out.println("Pay Rate :"+ RATE +"$" );
        System.out.println("Hours Worked :"+hoursWorked);
        System.out.println("Salary :"+wages);
        console.close();
    }
}
