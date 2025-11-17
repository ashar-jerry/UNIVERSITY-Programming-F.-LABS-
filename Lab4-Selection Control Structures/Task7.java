import java.util.Scanner;
public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first rectangle's length:");
        int len1 = sc.nextInt();

        System.out.println("Enter first rectangle's width:");
        int width1 = sc.nextInt();

        System.out.println("Enter second rectangle's length:");
        int len2 = sc.nextInt();

        System.out.println("Enter second rectangle's width:");
        int width2 = sc.nextInt();

        int area1 = len1 * width1;
        int area2 = len2 * width2;

        if (area1 > area2) {
            System.out.println("First rectangle has the greater area.");
        } else if (area2 > area1) {
            System.out.println("Second rectangle has the greater area.");
        }

        if (area1 == area2) {
            System.out.println("Both rectangles have the same area.");
        }
    }
}
