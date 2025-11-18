import java.util.Scanner;

public class Task2 {
    public static int reverse(int num) {
        int rev = 0;

        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;
        }
        return rev;
    }

    public static boolean isPalindrome(int num) {
        return num == reverse(num);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int num = sc.nextInt();

        System.out.println("Reversed number : " + reverse(num));

        if (isPalindrome(num)) {
            System.out.println("The number " + num + " is a Palindrome");
       }else {
            System.out.println("The number " + num + " is not a Palindrome");
        }
    }
}
