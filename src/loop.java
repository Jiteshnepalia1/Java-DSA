public class loop {
    static void main() {

        // First loop
        for (int i=1; i<=5; i++) {
            System.out.println("Value of i: " + i);
        }

        // example1
//        for (int i=1; i<=100000; i++) {
//            System.out.println("Jitesh Nepalia");
//        }

        // example2
        for (int i=2; i<=20; i+=2) {
            System.out.println(i);
        }

        // Nested For loop
        for (int i=1; i<=3; i++) {
            for (int j=1; j<=4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // example1
        for (int i=1; i<=3; i++) {
            for (int j=1; j<=3; j++) {
                System.out.println("i = " + i + " j = " + j);
            }
        }

        // Break Keyword: used to terminate the execution of a loop or a switch block.
        for (int i=1; i<=10; i++) {
            if (i==10) break;
            System.out.println(i);
        }

        System.out.println();

        // Continue Keyword: used to skip the current iteration and move to next iteration in a loop
        for (int i=1; i<=10; i++) {
            if (i==1 || i==2 || i==3 || i==4) continue;
            System.out.println(i);
        }

        //while loop
        //initalization
//        int i = 1;
//        while (i<=10) {
//            //process
//            System.out.println("Jitesh");
//            //updation
//            i++;
//        }

        // Nested while loop
//        int i = 1;
//        while (i<=2) {
//            int j = 1;
//
//            while (j<=3) {
//                System.out.println("i = " + i + " j = " + j);
//                j++;
//            }
//            i++;
//        }

        System.out.println();

        // do-while loop
        // init
        int i = 1;
        do {
            System.out.println(i);
            //updation
            i++;
        } while (i<=5);
        //condition

    }
}