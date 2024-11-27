package org.example;
import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the numerator.");
        int numerator = scanner.nextInt();
        System.out.println("Please enter the divisor");
        int divisor = scanner.nextInt();

        division(numerator, divisor);
        scanner.close();
    }

    public static void division(int numerator, int divisor) {
        float result = (float) numerator / divisor;
        System.out.println("Result of the division is: " + result);
    }
}
