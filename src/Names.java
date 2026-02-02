import java.util.ArrayList;
import java.util.Arrays;

public class Names {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(
                Arrays.asList("Diana", "Ulana", "Erzhan", "Aigerim", "Amir", "Aman", "Maksim")
        );

        names.removeIf(name -> name.length() % 2 == 0);

        System.out.println(names);
    }
}
