
class Employee {

    private String firstName;
    private String lastName;
    private int monthlySalary;

    // Parameterized constructor
    public Employee(String firstName, String lastName, int monthlySalary) 
    {
        this.firstName = firstName;
        this.lastName = lastName;

        if (monthlySalary > 0) 
            {
            this.monthlySalary = monthlySalary;
            } 
        else 
            {
            this.monthlySalary = 0;
            }
    }

    // Getters and Setters means methods
    public String getFirstName() 
    {
        return firstName;
    }

    public void setFirstName(String firstName) 
    {
        this.firstName = firstName;
    }

    public String getLastName() 
    {
        return lastName;
    }

    public void setLastName(String lastName) 
    {
        this.lastName = lastName;
    }

    public int getMonthlySalary() 
    {
        return monthlySalary;
    }

    public void setMonthlySalary(int monthlySalary) 
    {
        if (monthlySalary > 0) 
            {
            this.monthlySalary = monthlySalary;
            } 
        else 
            {
            this.monthlySalary = 0;
         }
    }

    // Calculate annual salary
    public int getAnnualSalary() {
        return monthlySalary * 12;
    }
}

public class Task3 
{
    public static void main(String[] args) 
    {

        Employee employee1 =
                new Employee("Ali", "Khan", 50000);

        Employee employee2 =
                new Employee("Ahmed", "Raza", 60000);

        // Initial salaries
        System.out.println("Initial Annual Salaries:");

        System.out.println(employee1.getFirstName() + " "
                + employee1.getLastName() + ": "
                + employee1.getAnnualSalary());

        System.out.println(employee2.getFirstName() + " "
                + employee2.getLastName() + ": "
                + employee2.getAnnualSalary());

        // 10% raise
        employee1.setMonthlySalary(
                (int)(employee1.getMonthlySalary() * 1.10));

        employee2.setMonthlySalary(
                (int)(employee2.getMonthlySalary() * 1.10));

        // Updated salaries
        System.out.println("\nAfter 10% Raise:");

        System.out.println(employee1.getFirstName() + " "
                + employee1.getLastName() + ": "
                + employee1.getAnnualSalary());

        System.out.println(employee2.getFirstName() + " "
                + employee2.getLastName() + ": "
                + employee2.getAnnualSalary());
    }
}