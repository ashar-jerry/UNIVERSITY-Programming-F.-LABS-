import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Number of students in Class a:");
        int a = sc.nextInt();
        System.out.println("Number of students in Class b:");
        int b = sc.nextInt();
        System.out.println("Number of students in Class c:");
        int c = sc.nextInt();
        int sum = a + b + c;
        int numOfDesks = sum / 2;
        System.out.println("Number of desks that can be purchased: " + numOfDesks);
        sc.close();
    }
}