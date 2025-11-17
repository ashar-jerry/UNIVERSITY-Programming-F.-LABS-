import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string containing the character 'h' at least twice:");
        String userInput = input.nextLine();
        int firstHIndex = userInput.indexOf('h');
        int lastHIndex = userInput.lastIndexOf('h');
        String beforeH = userInput.substring(0, firstHIndex);
        String afterH = userInput.substring(lastHIndex + 1);
        String finalResult = beforeH + afterH;
        System.out.println("Result after removing characters between first and last 'h': " + finalResult);
        input.close();
    }
}
