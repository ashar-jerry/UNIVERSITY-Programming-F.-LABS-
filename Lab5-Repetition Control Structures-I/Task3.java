import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int N = sc.nextInt();

        int count = 0;
        System.out.println("Enter " + N + " numbers:");

        for (int i = 0; i < N; i++) {
            int num = sc.nextInt();
            if (num == 0) {
                count++;  // Increment count if the number is zero
            }
        }

        System.out.println("Number of zeros = " + count);
    }
}
