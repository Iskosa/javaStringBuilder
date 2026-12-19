package javaStringBuilder;

import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        StringBuilder sentence = new StringBuilder(scanner.nextLine());

        for (int i = sentence.length() - 1; i >= 0; i--) {
            if (sentence.charAt(i) == ' ') {
                sentence.deleteCharAt(i);
            }
        }
        System.out.println("Result: " + sentence);
    }
}
