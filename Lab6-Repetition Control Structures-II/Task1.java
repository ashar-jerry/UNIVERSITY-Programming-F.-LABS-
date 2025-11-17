import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = Integer.MIN_VALUE;
        int index = 0;
        int currentIndex = 0;
        System.out.println("Enter numbers (end with 0):");
        while (true) {
            int num = sc.nextInt();
            if (num == 0) {
                break;
            }
            currentIndex++;
            if (num > max) {
                max = num;
                index = currentIndex;
            }
        }
        System.out.println("Position of the largest number: " + index);
    }
}
