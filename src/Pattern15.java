import java.util.Scanner;

public class Pattern15 {
    static void main() {
        // Pattern15 Numbered right-angled triangle
        /*

        1
        2 3
        4 5 6
        7 8 9 10
        11 12 13 14 15

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        int numbers = 1;

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=row; col++) {
                System.out.print(numbers + " ");
                numbers++;
            }
            System.out.println();
        }
    }
}