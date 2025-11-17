import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first integer:");
        int n1 = sc.nextInt();

        System.out.println("Enter second integer:");
        int n2 = sc.nextInt();

        System.out.println("Enter third integer:");
        int n3 = sc.nextInt();
        if (n1 == n2 && n2 == n3) {
            System.out.println("3");
        }
        if ((n1 == n2 && n2 != n3) ||
            (n2 == n3 && n1 != n2) ||
            (n1 == n3 && n2 != n3)) {
            System.out.println("2");
        }
        if (n1 != n2 && n2 != n3 && n1 != n3) {
            System.out.println("0");
        }
    }
}
