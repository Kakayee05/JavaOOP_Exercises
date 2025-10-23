package Student;
import java.util.ArrayList;

public class Student {
  private String name;
  private String grade;
  private ArrayList<String> courses = new ArrayList<>();

  public Student(String name, String grade) {
    this.name = name;
    this.grade = grade;
  }

  public void addCourse(String course) {
    courses.add(course);
    System.out.println("Successfully added the course " + course);
  }

  public void removeCourse(String course) {
    if (courses.remove(course)) {
      System.out.println(course + " has been removed.");
    } else {
      System.out.println(course + " not found in the list.");
    }
  }

  public void displayInfo() {
    System.out.println("Name: " + name);
    System.out.println("Grade: " + grade);
    System.out.println("Courses: " + courses);
  }

}
