import java.util.Scanner;

public class Arrays2D {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // decleration
//        int[][] arr;

        // allocation
//        arr = new int[3][4];

        // initalization
        int[][] brr = {
                {1, 2},
                {2, 3, 4, 5},
                {3, 4, 4, 5, 6, 7},
                {4}
        };

        // printing the elements of array
        // System.out.println(brr[3][1]);

        // printing the elements of array uing loop
        // traversal 2-D array
        for (int row=0; row<brr.length; row++) {
            for (int col=0; col<brr[row].length; col++) {
                System.out.print(brr[row][col] + " ");
            }
            System.out.println();
        }

        // Jagged array
        int[][] arr = new int[4][];

        arr[0] = new int[2];
        arr[1] = new int[5];
        arr[2] = new int[10];
        arr[3] = new int[1];

        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                System.out.print("Enter the element at [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
