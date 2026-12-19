package javaStringBuilder;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (character >= '0' && character <= '9') {
                text.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + text);
    }
}
