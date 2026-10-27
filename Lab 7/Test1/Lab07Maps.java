
import java.util.HashMap;
import java.util.Map;

public class Lab07Maps {
    public static void main(String[] args) {

        Map<String, String> students = new HashMap<>();

        students.put("260431", "Hamza");
        students.put("260432", "Abdullah");
        students.put("260433", "Dawood");
        students.put("260434", "Haani");
        students.put("260435", "Maaz");
        students.put("260436", "Saif");
        students.put("260437", "Sharjeel");


        System.out.println("All Students: " + students);
        System.out.println("Student 260432: " + students.get("260432"));

        students.put("260432", "Usman"); // overiding data at 260432

        System.out.println("After Update: " + students);
        System.out.println("Student 260432: " + students.get("260432"));
        System.out.println("Total Students: " + students.size());
    }
}
