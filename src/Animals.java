import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Animals {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>(
                Arrays.asList("Cat", "Rabbit", "Cow", "Dog", "Cat", "Rabbit", "Horse", "Dog")
        );

        HashSet<String> uniqueAnimals = new HashSet<>(animals);
        animals = new ArrayList<>(uniqueAnimals);

        System.out.println(animals);
    }
}
