package javaStringBuilder;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter word: ");
        String word = scanner.nextLine();
        StringBuilder reversed = new StringBuilder(word);
        reversed.reverse();
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + reversed);
    }
}
