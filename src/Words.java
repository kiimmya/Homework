import java.util.ArrayList;
import java.util.Arrays;

public class Words {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>(
                Arrays.asList("Apple", "Coconut", "Mango", "Banana", "Kiwi", "Orange", "Grape", "Peach")
        );

        for (int i = 0; i < words.size(); i++) {
            words.set(i, words.get(i).replaceAll("[AEIYOUaeiyou]", "*"));
        }

        System.out.println(words);
    }
}
