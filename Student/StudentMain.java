package Student;
public class StudentMain {
  public static void main(String[] args) {
    Student student1 = new Student("Kyle", "Grade 12");

    student1.addCourse("Math");
    student1.addCourse("Science");
    student1.displayInfo();

    student1.removeCourse("Math");
    student1.displayInfo();
  }
}
