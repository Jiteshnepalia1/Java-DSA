import java.util.Scanner;

public class Pattern20 {
    static void main() {
        // Pattern 20 numbered pyramid
        /*
           1
         2 2 2
       3 3 3 3 3
     4 4 4 4 4 4 4
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            // part1 spaces
            for (int space=1; space<=n-row; space++) {
                System.out.print("  ");
            }
            // part2 number triangle
            for (int col=1; col<=row; col++) {
                System.out.print(row + " ");
            }
            // part3 number triangle
            for (int col=1; col<=row-1; col++) {
                System.out.print(row + " ");
            }
            System.out.println();
        }
    }
}
