import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter books purchased by a customer in a month:");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Points earned by the customer: 0");
        } else if (num == 1) {
            System.out.println("Points earned by the customer: 5");
        } else if (num == 2) {
            System.out.println("Points earned by the customer: 15");
        } else if (num == 3) {
            System.out.println("Points earned by the customer: 30");
        } else if (num >= 4) {
            System.out.println("Points earned by the customer: 60");
        }
    }
}
