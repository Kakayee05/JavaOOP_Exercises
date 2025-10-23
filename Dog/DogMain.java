package Dog;
public class DogMain {
  public static void main(String[] args) {
    Dog dog1 = new Dog("Browny", "Golden Retriever");
    Dog dog2 = new Dog("Nark", "German Shepherd");

    System.out.println("----Dogs Details----");
    dog1.printDetails();
    dog2.printDetails();

    dog1.setName("Bella");
    dog1.setBreed("Poodle");

    dog2.setName("Cardo");
    dog2.setBreed("Philippine Aspin");

    System.out.println("----Updated Dogs Details----");
    dog1.printDetails();
    dog2.printDetails();
  }
}
