import java.util.ArrayList;
import java.util.Arrays;

public class Songs {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>(
                Arrays.asList("Sweater Weather", "Night Dancer", "Reflections", "Now Or Never", "Diet Mountain Dew")
        );

        String shortest = songs.get(0);
        for (String s : songs) {
            if (s.length() < shortest.length()) {
                shortest = s;
            }
        }

        System.out.println(shortest);
    }
}
