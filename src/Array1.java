public class Array1 {
    static void main() {
        // creating an array and sum the element of the array and print it.
        int[] arr = {10, 20, 30, 40, 50};

        // inital sum value
        int sum = 0;

        for (int i=0; i<arr.length; i++) {
            sum += arr[i];
        }

        // printing the sum of array element
        System.out.println("Sum of element of array: " + sum);
    }
}
