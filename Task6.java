package javaStringBuilder;

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid number.");
            return;
        }
        int n = scanner.nextInt();
        if (n < 1) {
            System.out.println("Invalid number.");
            return;
        }

        StringBuilder numbers = new StringBuilder();
        numbers.append(1);
        for (int number = 1; number < n; number++) {
            numbers.append(", ");
            numbers.append(number + 1);
        }
        System.out.println("Result: " + numbers);
    }
}
