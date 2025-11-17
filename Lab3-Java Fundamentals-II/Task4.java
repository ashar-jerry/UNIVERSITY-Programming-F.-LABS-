import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("The Number Of minutes Passed since midnight:");
        int N = input.nextInt();
        int hours = N / 60;
        int minute = N % 60;
        System.out.println("Hours Displayed on the digital clock: " + hours + " " + minute);
        input.close();
    }
}