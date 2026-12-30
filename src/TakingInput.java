import java.math.BigInteger;
import java.util.Scanner;

public class TakingInput {
    static void main() {
//        int a = 5;
//        int b = 1;
//        System.out.println(a + b);

        Scanner sc = new Scanner(System.in); //create the object of scaner class

        System.out.println("Enter the value for firstNum:");
        //to take integer input from user
        int firstNum = sc.nextInt();

        System.out.println("Enter the value for secondNum:");
        int secondNum = sc.nextInt();

        int ans = firstNum + secondNum;

        System.out.println("Answer is: " + ans);

        //taking big integer input
        System.out.println("Enter the value for BigInteger:");
        BigInteger bg = sc.nextBigInteger();
        System.out.println("Biginteger: " + bg);

        System.out.println("Enter the value for flag:");
        boolean flag = sc.nextBoolean();
        System.out.println("Enter the value for shortVal:");
        short shortVal = sc.nextShort();
        System.out.println("Enter the value for floatValue:");
        float floatValue = sc.nextFloat();

        System.out.println("flag is: " + flag);
        System.out.println("shortVal is: " + shortVal);
        System.out.println("floatValue is: " + floatValue);


    }
}