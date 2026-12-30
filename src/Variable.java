public class Variable {
    static void main() {

        // create // declare
        int age;
        //System.out.println(age); // Error-> because no value assign to variable

        //assign value
        age = 10;
        age = 11 ; // updating the variable value
        System.out.println(age);

        // define or initalize
        int totalMarks = 20;
        System.out.println(totalMarks);

        //Case Sensitive
        int weight = 80;
        int WEIGHT = 90;
        System.out.println("Weight:" + weight);
        System.out.println("Weight:" + WEIGHT);

        // subsequent Letters
        int height5 = 21;
        int height_Jitesh = 33;
        int height$12Jitesh = 44;
        int height_ = 22;
        int height$ = 23;

        //No Reserved Keywords
        //int class = 22;
        int main = 34;
        System.out.println(main);

        //length
        int helloJeekaiseHoSaareMyNameIsJiteshNepalia = 101;
        int a = 1;
        int b = 2;
        int c = 3;

        //constants
        // MAKE VARIABLES IN UPPER CASE IN JAVA BECAUSE OF CONVENTION
        int DAYS_IN_YEAR = 365;

        //CamelCase
        int myNameIsJiteshNeplaia = 51;
        //  int totalMarks = 100;

    }
}