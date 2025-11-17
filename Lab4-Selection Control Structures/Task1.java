public class Task1 {
    public static void main(String [] args) {
        int x = 10;
        int y = 15;
        int z = 20;

        boolean isGre = !(x>10);
        System.out.println ( "!(x>10) " + isGre );

        boolean isGri = (x <= 5 || y < 15 );
        System.out.println ( "x <= 5 || y < 15 " + isGri);

        boolean isGrin = ((x != 5) && (y != z) );
        System.out.println ( "(x != 5) && (y != z) " + isGrin);

        boolean isGron = (x >= z || (x + y >= z) );
        System.out.println ( "x >= z || (x + y >= z) " + isGron);

        boolean isGren = ((x <= y - 2) && (y >= z) || (z - 2 != 20) );
        System.out.println ( "(x <= y - 2) && (y >= z) || (z - 2 != 20) " + isGren);
    }   
}