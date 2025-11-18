public class Task1b {
   public static void reverse ( int num ) {
        while ( num != 0 ) {
          int digit = num%10;
          System.out.print (digit);
          num/=10; 
        }
       System.out.println ();
    }
    public static void main(String [] args) {
        System.out.print ( "Reversed number : " );
        reverse(456789);
    }
}
