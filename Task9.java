package javaStringBuilder;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder text = new StringBuilder("Hello");

        while (true) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextLine()) {
                break;
            }
            String option = scanner.nextLine();
            if (option.equals("1")) {
                System.out.print("Enter text: ");
                text.append(scanner.nextLine());
            } else if (option.equals("2") || option.equals("3")) {
                System.out.print("Enter index: ");
                if (!scanner.hasNextInt()) {
                    scanner.nextLine();
                    System.out.println("Invalid index.");
                    continue;
                }
                int index = scanner.nextInt();
                scanner.nextLine();

                if (index < 0 || index > text.length()) {
                    System.out.println("Invalid index.");
                } else if (option.equals("2")) {
                    System.out.print("Enter text: ");
                    text.insert(index, scanner.nextLine());
                } else if (index == text.length()) {
                    System.out.println("Invalid index.");
                } else {
                    text.deleteCharAt(index);
                }
            } else if (option.equals("4")) {
                text.reverse();
            } else if (option.equals("5")) {
                System.out.println("Text: " + text);
            } else if (option.equals("6")) {
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }
}
