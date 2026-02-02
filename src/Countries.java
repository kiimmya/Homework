import java.util.ArrayList;
import java.util.Arrays;

public class Countries {
    public static void main(String[] args) {
        ArrayList<String> countries1 = new ArrayList<>(
                Arrays.asList("Kyrgyzstan", "Kazakhstan", "South Korea", "France", "Italy", "Japan")
        );
        ArrayList<String> countries2 = new ArrayList<>(
                Arrays.asList("USA", "Spain", "South Korea", "India", "Italy", "Kazakhstan", "Japan")
        );
        ArrayList<String> common = new ArrayList<>(countries1);
        common.retainAll(countries2);

        System.out.println(common);
    }
}