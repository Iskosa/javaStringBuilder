package javaStringBuilder;

public class Task3 {
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("Hello beautiful world");
        sentence.delete(6, 16);
        System.out.println(sentence);
    }
}
