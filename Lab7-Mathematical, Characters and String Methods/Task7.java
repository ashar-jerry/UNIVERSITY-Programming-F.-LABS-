import java.util.Scanner;
public class Task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userInput = input.nextLine();
        int firstIndex = userInput.indexOf('f');
        int lastIndex = userInput.lastIndexOf('f');
        if (firstIndex != -1) {
            if (firstIndex == lastIndex) {
                System.out.println(firstIndex);
            } else {
                System.out.println(firstIndex + " " + lastIndex);
            }
        }
        input.close();
    }
}
