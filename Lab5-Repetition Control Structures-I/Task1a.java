import java.util.Scanner;
public class Task1a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A (start): ");
        int A = sc.nextInt();

        System.out.print("Enter B (end): ");
        int B = sc.nextInt();

        for (int i = A; i <= B; i++) {
            System.out.println(i);
        }
    }
}
