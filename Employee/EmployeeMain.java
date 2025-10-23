package Employee;
import java.text.DecimalFormat;

public class EmployeeMain {
  public static void main(String[] args) {
    Employee kyle = new Employee("Kyle Bernard", "Software Developer", 80000.10);
    DecimalFormat currency = new DecimalFormat("$#,###.00");

    System.out.println("--- Initial Employee Details ---");
    kyle.printDetails();

    double bonusPercentage = 0.12; 
    double bonusAmount = kyle.calculateSalaryBonus(bonusPercentage);

    System.out.println("\n--- Bonus Calculation ---");
    System.out.println("Calculated Bonus (" + (bonusPercentage * 100) + "%): " + currency.format(bonusAmount));

    System.out.println("\n--- Salary Update ---");
    kyle.updateSalary(100000);
    kyle.printDetails();


  }
}
