import java.util.Scanner;
public class Task9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = input.nextLine();

        int firstHIndex = userInput.indexOf('h');
        int lastHIndex = userInput.lastIndexOf('h');

        if (firstHIndex == -1 || firstHIndex == lastHIndex) {
            System.out.println(userInput);
        } else {
            String start = userInput.substring(0, firstHIndex + 1);
            String middle = userInput.substring(firstHIndex + 1, lastHIndex).replace('h', 'H');
            String end = userInput.substring(lastHIndex);
            String result = start + middle + end;
            System.out.println(result);
        }
        input.close();
    }
}