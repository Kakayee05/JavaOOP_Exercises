package Person;
public class PersonMain {
  public static void main(String[] args) {
    Person person1 = new Person("Kyle", 19);
    Person person2 = new Person("Kylla", 20);
    
    System.out.println("----Persons Details----");
    person1.printDetails();
    person2.printDetails();


  }
}
