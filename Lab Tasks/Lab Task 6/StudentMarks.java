import java.util.HashMap;
import java.util.Scanner;
public class StudentMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<String, Integer>();

        // Insert five student records
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter student name: ");
            String name = input.nextLine();

            System.out.print("Enter marks: ");
            int marks = Integer.parseInt(input.nextLine());

            students.put(name, marks);
        }

        // Display all students
        System.out.println("\nAll Student Records:");
        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
        }

        // Update marks
        System.out.print("\nEnter name to update marks: ");
        String updateName = input.nextLine();

        if (students.containsKey(updateName)) {
            System.out.print("Enter new marks: ");
            int newMarks = Integer.parseInt(input.nextLine());
            students.put(updateName, newMarks);
            System.out.println("Marks updated successfully.");
        } else {
            System.out.println("Student not found.");
        }

        // Search for a student
        System.out.print("\nEnter name to search: ");
        String searchName = input.nextLine();

        if (students.containsKey(searchName)) {
            System.out.println("Marks: " + students.get(searchName));
        } else {
            System.out.println("Student not found.");
        }

        // Display total number of students
        System.out.println("\nTotal Students: " + students.size());

        input.close();
    }
}
