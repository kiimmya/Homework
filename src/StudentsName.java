import java.util.ArrayList;
import java.util.Arrays;

public class StudentsName {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>(
                Arrays.asList("Ulana", null, "Diana", null, "Aigerim")
        );

        students.removeAll(Arrays.asList((String) null));

        System.out.println(students);
    }
}
