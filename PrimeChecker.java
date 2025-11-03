package oops;
import java.lang.Math;

public class PrimeChecker {

    /**
     * Checks if a given integer is a prime number.
     * @param num The integer to check.
     * @return true if the number is prime, false otherwise.
     */
    public static boolean isPrime(int num) {
        // 1. Handle Edge Cases
        // Numbers less than or equal to 1 are not prime.
        if (num <= 1) {
            return false;
        }

        // 2. Optimized Trial Division Check
        // We only need to check for divisors up to the square root of num.
        // If a number has a factor larger than its square root, it must also have one smaller.
        // The loop condition 'i * i <= num' is an efficient way to check 'i <= Math.sqrt(num)'.
        for (int i = 2; i * i <= num; i++) {
            // Check for divisibility
            if (num % i == 0) {
                // Found a divisor, so it's not prime
                return false;
            }
        }

        // If no divisors were found, the number is prime
        return true;
    }

    public static void main(String[] args) {
        int n1 = 17;
        int n2 = 15;
        int n3 = 1;
        
        System.out.println(n1 + " is prime: " + isPrime(n1)); // Output: 17 is prime: true
        System.out.println(n2 + " is prime: " + isPrime(n2)); // Output: 15 is prime: false
        System.out.println(n3 + " is prime: " + isPrime(n3)); // Output: 1 is prime: false
        System.out.println("2 is prime: " + isPrime(2));     // Output: 2 is prime: true
    }
}