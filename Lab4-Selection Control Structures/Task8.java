import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a month (in numeric form):");
        int month = sc.nextInt();

        System.out.println("Enter a day (in numeric form):");
        int day = sc.nextInt();

        System.out.println("Enter a 2-digit year (in numeric form):");
        int year = sc.nextInt();

        int n = month * day;

        if (n == year) {
            System.out.println("The date is magic");
        } else {
            System.out.println("The date is not magic");
        }
    }
}
