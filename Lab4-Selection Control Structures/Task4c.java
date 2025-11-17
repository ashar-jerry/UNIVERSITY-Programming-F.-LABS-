import java.util.Scanner;
public class Task4c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an integer:");
        int n = sc.nextInt();

        if (n > 0) {
            System.out.println("1");
        }

        if (n < 0) {
            System.out.println("-1");
        }

        if (n == 0) {
            System.out.println("0");
        }
    }
}
