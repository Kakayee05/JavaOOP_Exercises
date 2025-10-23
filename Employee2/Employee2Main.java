package Employee2;
public class Employee2Main {
  public static void main(String[] args) {
    Employee2 emp = new Employee2("John", 50000, 2018);

    System.out.println("Employee Name: " + emp.getName());
    System.out.println("Salary: $" + emp.getSalary());
    System.out.println("Hire Year: " + emp.getHireYear());
    emp.calculateYearsOfService(2025); 
  }
}
