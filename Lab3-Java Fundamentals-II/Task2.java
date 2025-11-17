import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of Student N:");
        int N = input.nextInt();
        System.out.println("Enter the number of apples K:");
        int K = input.nextInt();
        int applesPerStudent = K / N;
        int applesRemaining = K % N;
        System.out.println("Each student gets apple: " + applesPerStudent + " apple");
        System.out.println("Remaining Apples in basket: " + applesRemaining);
        input.close();
    }
}
