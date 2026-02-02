import java.util.ArrayList;
import java.util.Arrays;

public class Flowers {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>(
                Arrays.asList("Peony", "Sunflower", "Rose", "Tulip", "Rose", "Daisy", "Lily", "Rose")
        );

        System.out.println("First index: " + flowers.indexOf("Rose"));
        System.out.println("Last index: " + flowers.lastIndexOf("Rose"));
    }
}
