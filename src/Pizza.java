import java.util.ArrayList;

public class Pizza {
    public static void main(String[] args) {

        ArrayList<String> foods = new ArrayList<>();
        foods.add("Pizza");
        foods.add("Burger");
        foods.add("Pizza");
        foods.add("Taco");
        foods.add("Pizza");
        foods.add("Pasta");
        foods.add("Pizza");

        int count = 0;

        for (String food : foods) {
            if (food.equals("Pizza")) {
                count++;
            }
        }

        System.out.println(count);
    }
}