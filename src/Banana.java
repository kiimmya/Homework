import java.util.ArrayList;
import java.util.Arrays;

public class Banana {
    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Coconut");
        fruits.add("Lemon");
        fruits.add("Pear");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");

        fruits.removeAll(Arrays.asList("Banana"));

        System.out.println(fruits);
    }
}