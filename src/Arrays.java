import java.util.Scanner;

public class Arrays {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //  decleration
//        int arr[];

        // allocation
//        arr = new int[5];

        // init
        int[] brr = {10, 20, 30};

        // finding the length of array
        int n = brr.length;

        // acces the elements of array
//        System.out.println("Value at 0 index: " + brr[0]);
//        System.out.println("Value at 1 index: " + brr[1]);
//        System.out.println("Value at 2 index: " + brr[2]);

        // acces the array elements using loop
        for (int index=0; index<n; index++) {
            System.out.println("Value at " + index + " index: " + brr[index]);
        }

        //  acces array elements using for each loop
        for (int val: brr) {
            System.out.println(val);
        }

        // Taking input in an Arrya
        int[] arr = new int[5];

        for (int i=0; i<arr.length; i++) {
            System.out.print("Enter the " + i + "th element: ");
            arr[i] = sc.nextInt();
        }

        // displaying array using for each loop
        for (int val: arr) {
            System.out.println(val);
        }

        sc.close();
    }
}
