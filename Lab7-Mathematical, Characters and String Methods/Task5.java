import java.util.Scanner;
public class Task5 {
    public static String reverseString(String input) {
        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }
        return reversed;
    }
    public static void checkPalindrome(String input) {
        if (input.equals(reverseString(input))) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }
    }

    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = Input.nextLine();
        checkPalindrome(userInput);
        Input.close();
    }
}
