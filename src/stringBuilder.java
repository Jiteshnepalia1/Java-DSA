public class stringBuilder {
    static void main(String[] args) {
        // String Builders in java
//        StringBuilder sb = new StringBuilder("Hello");
//        sb.append(" world");
//
//        System.out.println(sb);

        // common StringBuilder methods

        StringBuilder sb = new StringBuilder("Hello");

        // append() method
        // Adds content to the end.
        sb.append(" Java");
        System.out.println(sb);

        // reverse() method
        // Reverses the character sequence.
        System.out.println(sb.reverse());

        // deleteCharAt() method
        // Removes the character at a specified index.
        sb.deleteCharAt(0);
        System.out.println(sb);

        // replace() method
        // Replaces a range of characters.
        sb.replace(0, 5, "Hey");
        System.out.println(sb);

        // insert() method
        // Inserts content at a specified index.
        sb.insert(0, "Hello ");
        System.out.println(sb);

    }
}
