import java.util.ArrayList;

public class EmployeeNames {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> IT = new ArrayList<>();
        IT.add("Diana");
        IT.add("Erzhan");

        ArrayList<String> HR = new ArrayList<>();
        HR.add("Ulana");
        HR.add("Maksim");

        ArrayList<String> SMM = new ArrayList<>();
        SMM.add("Aigerim");
        SMM.add("Amir");

        departments.add(IT);
        departments.add(HR);
        departments.add(SMM);

        for (ArrayList<String> dept : departments) {
            System.out.println(dept);
        }
    }
}
