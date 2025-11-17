import java.util.Scanner;

public class Task4a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first integer:");
        int n1 = sc.nextInt();

        System.out.println("Enter second integer:");
        int n2 = sc.nextInt();

        if (n1 > n2) {
            System.out.println("Smaller integer is " + n2);
        } else {
            System.out.println("Smaller integer is " + n1);
        }
    }
}
