public class Array3 {
    static void main(String[] args) {
        // creating the array and find the maximum element of array
        int[] arr = {4, 2, -5, 21, 15};

        // Approach1
        // storing the first element as maximum element;
//        int maxElement = arr[0];
//
//        for (int i=1; i<arr.length; i++) {
//            if (arr[i] > maxElement) maxElement = arr[i];
//        }

        // Approach2
        //  storing the the minimum element as minimum integer value
        int maxElement = Integer.MIN_VALUE;

        for (int i=0; i< arr.length; i++) {
            if (arr[i] > maxElement) maxElement = arr[i];
        }

        // printing the maximum element of the array
        System.out.println("Maximum element in array: " + maxElement);

    }
}
