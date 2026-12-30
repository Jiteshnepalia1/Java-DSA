public class DataTypes {
    static void main() {
        //Numeric DT - Integer, floatingPoint

        //Integer - short, byte, int, long

        //Byte
        byte num1 = 127;
        System.out.println(num1);

        //Short
        short num2 = 500;
        System.out.println(num2);

        //int
        int num3 = 50000;
        System.out.println(num3);

        // Long
        long num4 = 329421370;
        System.out.println(num4);

        //Floating DT - float, double

        //Float
        // float has limited precision (about 6–7 significant digits),
        // so values may be rounded when stored.
        //float num5 = 3.1424347f;
        float num5 = 3.142436f;
        System.out.println(num5);

        //double
        double num6 = 3.1424345464777779d;
        System.out.println(num6);

        //Non-Numeric DT - char, Boolean

        //boolean
        boolean eligibleToVote = true;
        System.out.println(eligibleToVote);

        //char
        char firstCharacter = 'a';
        System.out.println("My First Character is: " + firstCharacter);

        //adding character
        System.out.println((char) (firstCharacter + 2)); // typeCasting

        //typeCasting
        //converting value of one variable into another variable datatype

        //-> implicitTypeCasting
        //Converting small DT value into Bigger DT
        byte num7 = 127;
        long newNum = num7; //typeCasting
        System.out.println(newNum);

        //-> explicitTypeCasting
        //converting Bigger DT value into small DT

        //Case1 -> if the DT is in range of smaller DT (No data loss)
        long value1 = 123456789;
        int value2 = (int) value1; //typeCasting
        System.out.println(value2);

        //Case2 -> if the DT is not in a range of smaller DT (data loss)
//        long value3 = 12345678999;
//        int value4 = (int) value3; //typeCasting
//        System.out.println(value4);

    }
}