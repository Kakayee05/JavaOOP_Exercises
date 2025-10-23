package Employee2;
public class Employee2 {
  private String name;
  private double salary;
  private int hireYear;

  public Employee2(String name, double salary, int hireYear) {
    this.name = name;
    this.salary = salary;
    this.hireYear = hireYear;
  }

  public void calculateYearsOfService(int currentYear) {
    int years = currentYear - hireYear;
    System.out.println("Years of Service: " + years);
  }

  public int getHireYear() {
    return hireYear;
  }

  public String getName() {
    return name;
  }

  public double getSalary() {
    return salary;
  }
}
