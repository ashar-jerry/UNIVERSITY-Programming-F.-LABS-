import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers (end with 0):");
        int prev = sc.nextInt();
        int count = 0;
        while (true) {
            int num = sc.nextInt();
            if (num == 0) {
                break;
            }
            if (num > prev) {
                count++;            }
            prev = num;
        }
        System.out.println("Count = " + count);
    }
}
