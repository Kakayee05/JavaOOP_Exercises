package School;

public class SchoolMain {
  public static void main(String[] args) {
    School school = new School();

    Student s1 = new Student("Alice");
    Student s2 = new Student("Bob");

    Teacher t1 = new Teacher("Mr. Smith");
    Teacher t2 = new Teacher("Ms. Johnson");

    Class c1 = new Class("Math 101");
    Class c2 = new Class("Science 201");

    school.addStudent(s1);
    school.addStudent(s2);

    school.addTeacher(t1);
    school.addTeacher(t2);

    school.createClass(c1);
    school.createClass(c2);

    school.displayAll();

    school.removeStudent("Bob");
    school.removeTeacher("Mr. Smith");

    school.displayAll();
  }
}
