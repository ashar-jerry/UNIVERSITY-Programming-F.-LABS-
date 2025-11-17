import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a decimal number (0 to 15): ");
        int decimalNumber = input.nextInt();
        if (decimalNumber >= 0 && decimalNumber <= 15) {
            System.out.println("The hexadecimal value is " + Integer.toHexString(decimalNumber).toUpperCase());
        } else {
            System.out.println(decimalNumber + " is an invalid input");
        }

        System.out.print("Enter a hexadecimal digit: ");
        String hexDigit = input.next();
        int decimalValue = Integer.parseInt(hexDigit, 16);
        String binaryValue = Integer.toBinaryString(decimalValue);

        System.out.println("The binary value is " + binaryValue);
        input.close();
    }
}