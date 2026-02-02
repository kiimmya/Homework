import java.util.ArrayList;

public class Books {
    public static void main(String[] args) {

        ArrayList<String> books1 = new ArrayList<>();
        books1.add("Harry Potter");
        books1.add("Murder on the Orient Express");
        books1.add("Don Quixote");
        books1.add("The Lord of the Rings");

        ArrayList<String> books2 = new ArrayList<>();
        books2.add("The Hobbit");
        books2.add("The Lord of the Rings");
        books2.add("Harry Potter");
        books2.add("The Da Vinci Code");

        ArrayList<String> mergedBooks = new ArrayList<>(books1);

        for (String book : books2) {
            if (!mergedBooks.contains(book)) {
                mergedBooks.add(book);
            }
        }

        System.out.println(mergedBooks);
    }
}