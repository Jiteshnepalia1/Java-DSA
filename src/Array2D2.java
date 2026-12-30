import java.util.Scanner;

public class Array2D2 {
    static void main(String[] args) {
        // finding the product of all the elements of array

        Scanner sc = new Scanner(System.in);

        // inital product
        int product = 1;

        // declearing array
        int[][] arr = new int[2][3];

        // taking input from the user
        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                System.out.print("Enter the element at [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }

        // doing product of the elements of array
        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) product *= arr[i][j];
        }

        // displaying the product of all the elements of array
        System.out.println("Product of all the elements of array: " + product);

        sc.close();
    }
}
