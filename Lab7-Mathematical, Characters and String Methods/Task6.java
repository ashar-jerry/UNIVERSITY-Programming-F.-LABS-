import java.util.Scanner;
public class Task6 {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter two words: ");
        String firstWord = inputScanner.next();
        String secondWord = inputScanner.next();
        System.out.print("Reversed order: " + secondWord + " " + firstWord);
        inputScanner.close();
    }
}
