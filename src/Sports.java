import java.util.ArrayList;
import java.util.Arrays;

public class Sports {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>(
                Arrays.asList("Volleyball", "Football", "Swimming", "Tennis", "Basketball")
        );

        ArrayList<String> subList = new ArrayList<>(
                Arrays.asList("Football", "Tennis", "Swimming", "Chess")
        );

        if (sports.containsAll(subList)) {
            System.out.println("Sublist is present");
        } else {
            System.out.println("Sublist is NOT present");
        }
    }
}
