import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an ASCII value: ");
        int asciiValue = input.nextInt();
        char asciiChar = (char) asciiValue;
        System.out.println("The character for ASCII value " + asciiValue + " is " + asciiChar);

        System.out.print("Enter a character: ");
        char characterInput = input.next().charAt(0);
        int unicodeValue = characterInput;
        System.out.println("The Unicode value for character " + characterInput + " is " + unicodeValue);
        input.close();
    }
}
