public class Array4 {
    static void main(String[] args) {
        // create an array and find its minimum element in array

        int[] arr = {3, 2, -5, 21, 10};

        // storing the maximum element as maximum integer value
        int minElement = Integer.MAX_VALUE;

        for (int i=0; i<arr.length; i++) {
            if (minElement > arr[i]) minElement = arr[i];
        }

        // printing the minimum element of array
        System.out.println("Minimum element of array: " + minElement);

    }
}
