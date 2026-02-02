import java.util.ArrayList;
import java.util.Arrays;

public class MoviesTitles2 {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>(
                Arrays.asList("Avatar", "Titanic", "Avengers", "Home Alone", "Mean Girls", "La La Land")
        );

        String largest = "", secondLargest = "";

        for (String m : movies) {
            if (m.length() > largest.length()) {
                secondLargest = largest;
                largest = m;
            } else if (m.length() > secondLargest.length() && !m.equals(largest)) {
                secondLargest = m;
            }
        }

        System.out.println("Second largest: " + secondLargest);
    }
}
