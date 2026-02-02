import java.util.ArrayList;
import java.util.Arrays;

public class Numbers {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        ArrayList<Integer> numberList = new ArrayList<>(Arrays.asList(numbers));

        System.out.println(numberList);
    }
}
