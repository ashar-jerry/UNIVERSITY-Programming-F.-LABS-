import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInput = input.nextLine();
        System.out.println(userInput.charAt(2));
        System.out.println(userInput.charAt(userInput.length() - 2));
        System.out.println("" + userInput.charAt(0) + userInput.charAt(1) + userInput.charAt(2) + userInput.charAt(3) + userInput.charAt(4));

        for (int i = 0; i < userInput.length() - 2; i++) {
            System.out.print(userInput.charAt(i));
        }
        System.out.println();
        for (int i = 0; i < userInput.length(); i++) {
            if (i % 2 == 0) {
                System.out.print(userInput.charAt(i));
            }
        }
        System.out.println();
        for (int i = 0; i < userInput.length(); i++) {
            if (i % 2 != 0) {
                System.out.print(userInput.charAt(i));
            }
        }
        System.out.println();
        for (int i = userInput.length() - 1; i >= 0; i--) {
            System.out.print(userInput.charAt(i));
        }
        System.out.println();
        for (int i = userInput.length() - 1; i >= 0; i -= 2) {
            System.out.print(userInput.charAt(i));
        }
        System.out.println();
        System.out.println(userInput.length());
        input.close();
    }
}
