import java.util.Scanner;

public class Array2D1 {
    static void main(String[] args) {
        // find the sum of all the elements in 2D array
        Scanner sc = new Scanner(System.in);

        // declearing 2-D array
        int[][] arr = new int[2][3];

        int sum = 0;

        // Taking input from the user
        for (int i=0; i< arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                System.out.print("Enter the element at [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        // Doing sum of each element of array
        for (int i=0; i< arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) sum += arr[i][j];
        }

        // displaying sum of all the elements of array
        System.out.println("Sum of all the elements of array: " + sum);

        sc.close();
    }
}
