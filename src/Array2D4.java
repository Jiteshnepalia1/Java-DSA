import java.util.Scanner;

public class Array2D4 {
    static void main(String[] args) {
        // find the maximum element present in 2-D array
        Scanner sc = new Scanner(System.in);

        // Storing the max integer value
        int maxElement = Integer.MIN_VALUE;

        // declearing the array
        int[][] arr = new int[2][3];

        // taking input from the user
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print("Enter the element at [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        // finding the max element form array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > maxElement) {
                    maxElement = arr[i][j];
                }
            }
        }

        // displaying the max element of array
        System.out.println("Maximum element of arry: " + maxElement);

        sc.close();
    }
}
