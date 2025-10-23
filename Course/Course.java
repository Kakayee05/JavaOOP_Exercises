package Course;

public class Course {
  protected String courseName;
  protected String instructor;
  protected int credits;

  public Course(String courseName, String instructor, int credits) {
    this.courseName = courseName;
    this.instructor = instructor;
    this.credits = credits;
  }

  public void displayDetails() {
    System.out.println("Course Name: " + courseName);
    System.out.println("Instructor: " + instructor);
    System.out.println("Credits: " + credits);
  }
}
