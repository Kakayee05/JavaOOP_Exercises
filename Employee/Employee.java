package Employee;

public class Employee {
  private String name;
  private String jobTitle;
  private double salary;

  public Employee(String name, String jobTitle, double salary) {
    this.name = name;
    this.jobTitle = jobTitle;
    this.salary = salary;
  }

  public double calculateSalaryBonus(double percentage) {
    return salary * percentage;
  }

  public void updateSalary(double updateSalary) {
    this.salary = updateSalary;
  }

  public double getSalary() {
    return salary;
  }

  public void printDetails() {
    System.out.println("----------------------------------------");
    System.out.println("Employee Name: " + name);
    System.out.println("Job Title: " + jobTitle);
    System.out.println("Current Salary: " + salary);
    System.out.println("----------------------------------------");
  }

}
