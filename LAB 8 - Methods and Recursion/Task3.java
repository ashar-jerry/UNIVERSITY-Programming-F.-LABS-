import java.util.Scanner;

public class Task3 {
    public static void displaySortedNumbers(double num1, double num2, double num3) {
        
        if (num1 > num2) {
            double temp = num1; num1 = num2; num2 = temp;
        }
        if (num1 > num3) {
            double temp = num1; num1 = num3; num3 = temp;
        }
        if (num2 > num3) {
            double temp = num2; num2 = num3; num3 = temp;
        }
        
        System.out.println(num1 + " " + num2 + " " + num3);
    }
    public static void main (String [] args ) {
      Scanner sc = new Scanner(System.in);

        double num1,num2,num3;
        System.out.println("Enter Three numbers : " );
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        num3 = sc.nextInt();
        
         System.out.println("Increaing order of the numbers are : "  );
         displaySortedNumbers(num1,num2,num3);
         
    }   
}
