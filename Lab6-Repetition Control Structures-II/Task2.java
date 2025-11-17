import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.println("Enter numbers (end with 0):");
        while (true) {
            int num = sc.nextInt();
            if (num == 0) {
                break;
            }
            if (num % 2 == 0) {
                count++;
            }
        }
        System.out.println("Number of even elements = " + count);
    }
}
