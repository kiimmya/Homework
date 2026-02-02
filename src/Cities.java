import java.util.ArrayList;
import java.util.Arrays;

public class Cities {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(
                Arrays.asList("Bishkek", "Almaty", "Seoul", "Paris", "New_York", "Tokyo")
        );

        String[] cityArray = cities.toArray(new String[0]);

        for (String city : cityArray) {
            System.out.println(city);
        }
    }
}
