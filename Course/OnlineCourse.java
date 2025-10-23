package Course;

public class OnlineCourse extends Course {
  private String platform;
  private int duration; // in hours

  public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
    super(courseName, instructor, credits);
    this.platform = platform;
    this.duration = duration;
  }

  @Override
  public void displayDetails() {
    super.displayDetails();
    System.out.println("Platform: " + platform);
    System.out.println("Duration: " + duration + " hours");
  }

  public void checkCertificateEligibility() {
    if (duration >= 40) {
      System.out.println("✅ Eligible for Certificate");
    } else {
      System.out.println("❌ Not Eligible for Certificate (Duration must be at least 40 hours)");
    }
  }
}
