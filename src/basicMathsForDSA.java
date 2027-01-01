import java.io.IOException;
import java.util.Scanner;

public class basicMathsForDSA {

    static void printDigitOfANumber(int n) {
        try {
            // printing digits of a number
            System.out.print("Digits of a number: ");
            for (int i = n; i > 0; i = i / 10) {
                System.out.print((i % 10) + " ");
            }
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    static int countDigitsOfANumber(int n) {
        int count = 0;
        try {
            // count digits of a number

            while (n != 0) {
                n /= 10;
                count++;
            }
            //return count;
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } finally {
            return count;
        }
    }

    static int sumOfDigitsOfANumber(int n) {
        int sum = 0;
        try {
            // sum of digits of a number
            for (int i = n; i > 0; i /= 10) {
                int remainder = i % 10;
                sum += remainder;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            return sum;
        }
    }

    static int reverseANumber(int n) {
        int reverse = 0;
        try {
            // Reverse a number
            for (int i = n; i > 0; i /= 10) {
                int remainder = i % 10;
                reverse = (reverse * 10) + remainder;
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } finally {
            return  reverse;
        }
    }

    static boolean palindromeNumber(int n) {
        int reverse = 0;
        try {
            reverse = reverseANumber(n);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            boolean palindromeDecider = (n == reverse) ? true : false;
            return palindromeDecider;
        }
    }

    static boolean primeNumber(int n) {
        boolean isPrime = true;
        try {
           if (n <= 1) {
               isPrime = false;
            } else {
               for (int i=2; (i * i) <= n; i++) {
                   if ((n % i) == 0) {
                       isPrime = false;
                       break;
                   }
               }
           }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            return isPrime;
        }
    }

    static int GCD(int a, int b) {
        try {
            // Greatest Common Devisor (GCD) of a, b using Euclidean algo
            // GCD(a, b) = GCD(b, a%b)
                while (b != 0) {
                    int oldValueOfB = b;
                    b = a % b;
                    a = oldValueOfB;
                }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            return a;
        }
    }

    static int LCM(int a, int b) {
        // Least Common Multiple (LCM) of a, b
        // LCM x HCF = a * b => LCM = (a * b) / GCD
        int lcm = 0;
        try {
            lcm = (a * b) / GCD(a, b);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            return lcm;
        }
    }

    static int factorial(int n) {
        int temp = 1;
        try {
            for (int i = 1; i <= n; i++) {
                    temp *= i;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            return temp;
        }
    }

    static boolean armstrongNumber(int n) {
        int orignalNumber = n;
        int sum = 0;
        try {
            int numberOfDigits = String.valueOf(n).length();
            while (n > 0) {
                int remainder = n % 10;
                sum += (int) Math.pow(remainder, numberOfDigits);
                n /= 10;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            return orignalNumber == sum;
        }
    }
    static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number: ");
            int n = sc.nextInt();

            printDigitOfANumber(n);

            System.out.println();

            System.out.println("Digits of a number: " + countDigitsOfANumber(n));

            System.out.println("Sum of Digits of a Number: " + sumOfDigitsOfANumber(n));

            System.out.println("Reverse of a Number: " + reverseANumber(n));

            System.out.println("Given number is palindrome: " + palindromeNumber(n));

            System.out.println("Given number is a prime number: " + primeNumber(n));

            // GCD of a and b
            System.out.print("Enter a: ");
            int a = sc.nextInt();
            System.out.print("Enter b: ");
            int b = sc.nextInt();
            System.out.println("GCD(" + a + ", " + b + ") = " + GCD(a, b));

            // LCM of a and b
            System.out.println("LCM of " + a + " and " + b + " = " + LCM(a, b));

            System.out.print("Enter a number for finding the factorial: ");
            int number = sc.nextInt();
            // factorial of a number
            System.out.println("Factorial of " + number + ": " + factorial(number));

            System.out.print("Enter a number to check weather a number is armstronngNumber: ");
            int armStrongNumber = sc.nextInt();
            System.out.println("Armstrong Number: " + armstrongNumber(armStrongNumber));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
