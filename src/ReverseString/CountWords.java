package ReverseString;

public class CountWords {

    public static void main(String[] args) {

        String sentence = "my name is vipin";
        String[] store = sentence.split(" ");
        int count = store.length;

        System.out.println("Number of words: " + count);
        System.out.println(store.length);
    }
}