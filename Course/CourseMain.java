package Course;

public class CourseMain {
  public static void main(String[] args) {
    OnlineCourse course1 = new OnlineCourse("Java Programming", "Mr. Cruz", 3, "Udemy", 50);
    OnlineCourse course2 = new OnlineCourse("HTML Basics", "Ms. Reyes", 2, "Coursera", 25);

    System.out.println("=== Course 1 Details ===");
    course1.displayDetails();
    course1.checkCertificateEligibility();

    System.out.println("\n=== Course 2 Details ===");
    course2.displayDetails();
    course2.checkCertificateEligibility();
  }
}
