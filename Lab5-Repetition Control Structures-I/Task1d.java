import java.util.Scanner;
public class Task1d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum += i * i * i;  // Adds the cube of i to sum
        }
        System.out.println("Sum of cubes = " + sum);
    }
}