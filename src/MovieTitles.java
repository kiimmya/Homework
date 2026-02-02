import java.util.ArrayList;

public class MovieTitles {
    public static void main(String[] args) {

        ArrayList<String> movies = new ArrayList<>();
        movies.add("Avatar");
        movies.add("Titanic");
        movies.add("Avengers");
        movies.add("Home Alone");
        movies.add("Mean Girls");
        movies.add("La La Land");

        String longest = movies.get(0);

        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        System.out.println("Longest title: " + longest);
    }
}