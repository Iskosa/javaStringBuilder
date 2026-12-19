package javaStringBuilder;

public class Task2 {
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("I love programming");
        sentence.insert(7, "Java ");
        System.out.println(sentence);
    }
}
