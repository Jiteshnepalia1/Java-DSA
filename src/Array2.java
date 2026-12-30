public class Array2 {
    static void main(String[] args) {
        // create an array and multiply the element of the array and print it.
        int[] arr = {2, 3, 10, 20};

        // initial multiple
        int multiple = 1;

        // multiplying the array elements
        for (int i=0; i<arr.length; i++) multiple *= arr[i];

        // printing the product of array element
        System.out.println("Produt of array element: " + multiple);
    }
}
