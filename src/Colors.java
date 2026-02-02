import java.util.ArrayList;

public class Colors {
    public static void main(String[] args) {

        ArrayList<String> colors = new ArrayList<>();
        colors.add("White");
        colors.add("Red");
        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Orange");

        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "Black");
        }

        System.out.println(colors);
    }
}
