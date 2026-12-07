// Employee Class Definition
class Employee {
    private String firstName;
    private String lastName;
    private int monthlySalary;

    public Employee(String firstName, String lastName, int monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        setMonthlySalary(monthlySalary);
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setMonthlySalary(int monthlySalary) {
        this.monthlySalary = monthlySalary > 0 ? monthlySalary : 0;
    }
    public int getMonthlySalary() {
        return monthlySalary;
    }
    public int getYearlySalary() {
        return monthlySalary * 12;
    }
}
public class testCodeRunnerFile {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Qaiser", "Ali", 1000);
        Employee employee2 = new Employee("Mohsin", "Abid", 3000);

        printYearlySalary(employee1);
        printYearlySalary(employee2);
        employee1.setMonthlySalary((int) (employee1.getMonthlySalary() * 1.10));
        employee2.setMonthlySalary((int) (employee2.getMonthlySalary() * 1.10));

        System.out.println("\n--- After 10% Raise ---");
        printYearlySalary(employee1);
        printYearlySalary(employee2);
    }
    private static void printYearlySalary(Employee employee) {
        System.out.println(employee.getFirstName() + " " + employee.getLastName()
                + "'s Yearly Salary: $" + employee.getYearlySalary());
    }
}