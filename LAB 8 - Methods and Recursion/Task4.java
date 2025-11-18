public class Task4 {
    public static int numberOfDaysInAYear ( int year ) {
         int days;

         if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            days = 366;
        } else {
            days = 365;
        }

        return days;
    }

    public static void main (String [] args ) {
        int days=0;

        for (int year=2000; year <=2020 ; year++ ) {

             numberOfDaysInAYear ( year );
             days += numberOfDaysInAYear (year);
        }

        System.out.println ("The number of days from 2000 to 2020 are :"  + days  );

    }    
}
