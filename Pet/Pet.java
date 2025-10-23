package Pet;

public class Pet {
  protected String name;
  protected String species;
  protected int age;

  public Pet(String name, String species, int age) {
    this.name = name;
    this.species = species;
    this.age = age;
  }

  public int calculateHumanYears() {
    return age * 7;
  }

  public void displayDetails() {
    System.out.println("Name: " + name);
    System.out.println("Species: " + species);
    System.out.println("Age: " + age + " years");
    System.out.println("Age in Human Years: " + calculateHumanYears());
  }
}
