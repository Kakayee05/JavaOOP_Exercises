package School;

import java.util.ArrayList;

class Student {
  private String name;

  public Student(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }
}

class Teacher {
  private String name;

  public Teacher(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }
}

class Class {
  private String className;

  public Class(String className) {
    this.className = className;
  }

  public String getClassName() {
    return className;
  }
}

public class School {
  private ArrayList<Student> students = new ArrayList<>();
  private ArrayList<Teacher> teachers = new ArrayList<>();
  private ArrayList<Class> classes = new ArrayList<>();

  public void addStudent(Student student) {
    students.add(student);
    System.out.println("Added student: " + student.getName());
  }

  public void removeStudent(String name) {
    for (Student s : students) {
      if (s.getName().equalsIgnoreCase(name)) {
        students.remove(s);
        System.out.println("Removed student: " + name);
        return;
      }
    }
    System.out.println("Student not found: " + name);
  }

  public void addTeacher(Teacher teacher) {
    teachers.add(teacher);
    System.out.println("Added teacher: " + teacher.getName());
  }

  public void removeTeacher(String name) {
    for (Teacher t : teachers) {
      if (t.getName().equalsIgnoreCase(name)) {
        teachers.remove(t);
        System.out.println("Removed teacher: " + name);
        return;
      }
    }
    System.out.println("Teacher not found: " + name);
  }

  public void createClass(Class newClass) {
    classes.add(newClass);
    System.out.println("Created class: " + newClass.getClassName());
  }

  public void displayAll() {
    System.out.println("\nStudents:");
    for (Student s : students) System.out.println("- " + s.getName());

    System.out.println("\nTeachers:");
    for (Teacher t : teachers) System.out.println("- " + t.getName());

    System.out.println("\nClasses:");
    for (Class c : classes) System.out.println("- " + c.getClassName());
  }
}