package javaStringBuilder;

import java.util.Locale;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name: ");
            names[i] = scanner.nextLine();
            System.out.print("Enter age: ");
            ages[i] = scanner.nextInt();
            scanner.nextLine();

            while (true) {
                System.out.print("Enter grade: ");
                if (scanner.hasNextInt()) {
                    int grade = scanner.nextInt();
                    scanner.nextLine();
                    if (grade >= 0 && grade <= 100) {
                        grades[i] = grade;
                        break;
                    }
                } else {
                    scanner.nextLine();
                }
                System.out.println("Invalid grade.");
            }
        }

        StringBuilder report = new StringBuilder("===== STUDENT REPORT =====\n");
        int total = 0;
        for (int i = 0; i < names.length; i++) {
            report.append(i + 1).append(". ").append(names[i]);
            report.append(" | Age: ").append(ages[i]);
            report.append(" | Grade: ").append(grades[i]).append('\n');
            total += grades[i];
        }
        double average = (double) total / grades.length;
        report.append("Average grade: ");
        report.append(String.format(Locale.US, "%.2f", average));
        System.out.println(report.toString());
    }
}
