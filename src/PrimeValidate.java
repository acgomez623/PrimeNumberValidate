/**
 * Program: Prime Number Validate
 * Institution: Politécnico Grancolombiano
 * Author: Angie Gómez
 *
 * Description:
 * This program reads a positive integer number between 2 and 2,000,000
 * and determines if the number is prime or not.
 * 
 * Input: An integer number n, such that 2 <= n <= 2,000,000.
 * Output: Prints "prime" if the number is prime, otherwise prints "not prime".
 *
 */

import java.util.Scanner;

public class PrimeValidate {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        // Read the input number
        int number = scanner.nextInt();
        scanner.close();

        // Check if the number is within the valid range
        if (number < 2 || number > 2000000) {
            System.out.println("Input number out of range (2 - 2000000).");
            return;
        }

        // Determine if the number is prime using the method isPrime
        if (isPrime(number)) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }
    }

    /**
     * Method to check if a number is prime.
     * A prime number is divisible only by 1 and itself.
     *
     * @param n the number to check
     * @return true if the number is prime, false otherwise
     */
    public static boolean isPrime(int n) {
        // Special case: 2 is the smallest prime
        if (n == 2) return true;

        // Even numbers greater than 2 are not prime
        if (n % 2 == 0) return false;

        // Check divisibility up to the square root of n
        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i += 2) {
            if (n % i == 0) {
                return false; // Found a divisor, number is not prime
            }
        }
        return true; // No divisors found, number is prime

	}

}
