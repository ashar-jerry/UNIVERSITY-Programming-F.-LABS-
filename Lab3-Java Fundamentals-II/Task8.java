import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer between 0 and 1000: ");
        int num = sc.nextInt();
        int digit1 = num / 100;
        int digit3 = (num / 10) % 10;
        int digit2 = num % 10;
        int sum = digit1 + digit2 + digit3;
        System.out.println("The sum of all digits of the number: " + sum);
        sc.close();
    }
}