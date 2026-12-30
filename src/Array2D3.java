import java.util.Scanner;

public class Array2D3 {
    static void main(String[] args) {
        // find the minimum element present in 2-D array
        Scanner sc = new Scanner(System.in);

        // Storing the maximum integer value
        int minElement = Integer.MAX_VALUE;

        // declearing the array
        int[][] arr = new int[2][3];

        // taking input from the user
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print("Enter the element at [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        // finding the min element form array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] < minElement) {
                    minElement = arr[i][j];
                }
            }
        }

        // displaying the min element of array
        System.out.println("Minimum element of arry: " + minElement);

        sc.close();
    }
}
