import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int size = 5;
        do {
            System.out.print("Enter the Pattern You want to Print\n" +"(1) Rectangular\n" +"(2) Left Right Triangle\n" +"(3) Right Right Triangle\n" +"(4) Equilateral Triangle\n" +"(5) Equilateral Triangle with Numbers\n" +"Your Choice (Press 0 to exit): ");
            n = sc.nextInt();
            System.out.println();
            switch (n) {
                case 1:
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < 12; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 2:
                    for (int i = 1; i <= size; i++) {
                        for (int j = 0; j < i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    for (int i = 1; i <= size; i++) {
                        for (int j = 0; j < size - i; j++) {
                            System.out.print(" ");
                        }
                        for (int j = 0; j < i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 4:
                    for (int i = 1; i <= size; i++) {
                        for (int j = 0; j < size - i; j++) {
                            System.out.print(" ");
                        }
                        for (int j = 0; j < (2 * i - 1); j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;
                case 5:
                    for (int i = 1; i <= size; i++) {
                        for (int j = 0; j < size - i; j++) {
                            System.out.print(" ");
                        }
                        for (int j = 0; j < (2 * i - 1); j++) {
                            System.out.print(i);
                        }
                        System.out.println();
                    }
                    break;
                case 0:
                case -1:
                    System.out.println("Program Finished.");
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (n != 0 && n != -1);
        sc.close();
    }
}