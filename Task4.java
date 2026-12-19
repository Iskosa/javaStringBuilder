package javaStringBuilder;

public class Task4 {
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("I like Pythin");
        sentence.setCharAt(11, 'o');
        System.out.println(sentence);
    }
}
