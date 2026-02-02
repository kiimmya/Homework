import java.util.ArrayList;
import java.util.Arrays;

public class Fruits2 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>(
                Arrays.asList("Apple", "Coconut", "Mango", "Banana", "Kiwi", "Orange", "Grape", "Peach")
        );

        ArrayList<Integer> lengths = new ArrayList<>();

        for (String f : fruits) {
            lengths.add(f.length());
        }

        System.out.println(lengths);
    }
}
