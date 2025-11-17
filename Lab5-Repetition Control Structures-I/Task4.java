import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while (true) {
            System.out.println("Enter the numbers:");
            int num = sc.nextInt();
            if (num == 0) {
                break;
            }
            count++;
        }
        System.out.println("Number of non-zero entries: " + count);
    }
}
