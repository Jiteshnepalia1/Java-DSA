import java.util.Scanner;

public class Pattern19 {
    static void main() {
        // Pattern19 number pyramid
        /*
               1
             1 2 1
           1 2 3 2 1
         1 2 3 4 3 2 1

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            // part1 spaces
            for (int space=1; space<=(n-row); space++) {
                System.out.print("  ");
            }
            // part2 triangle with number
            for (int col=1; col<=row; col++) {
                System.out.print(col + " ");
            }
            // part3 triangle with number
            int decRowValue = row -1;
            for (int col=1; col<=row-1; col++) {
                System.out.print(decRowValue + " ");
                decRowValue--;
            }
            System.out.println();
        }
    }
}
