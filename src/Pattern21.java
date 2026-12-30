import java.util.Scanner;

public class Pattern21 {
    static void main() {
        // pattern21 Alphabetic Pyramid
        /*
             A
           A B A
         A B C B A
       A B C D C B A
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            // part1 spaces
            for (int space=1; space<=n-row; space++) {
                System.out.print("  ");
            }
            // Part2 alphabetic triangle
            for (int col=1; col<=row; col++) {
                System.out.print((char) (col+64) + " ");
            }
            // part3 alphabetic triangle
            int decRowValue = row - 1;
            for (int col=1; col<=row-1; col++) {
                System.out.print((char) (decRowValue + 64) + " ");
                decRowValue--;
            }
            System.out.println();
        }
    }
}
