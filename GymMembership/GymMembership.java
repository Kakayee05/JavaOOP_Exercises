package GymMembership;

public class GymMembership {
  protected String memberName;
  protected String membershipType;
  protected int duration; 

  public GymMembership(String memberName, String membershipType, int duration) {
      this.memberName = memberName;
      this.membershipType = membershipType;
      this.duration = duration;
  }

  public double calculateMembershipFee() {
      double monthlyRate;
      if (membershipType.equalsIgnoreCase("Basic")) {
          monthlyRate = 800;
      } else if (membershipType.equalsIgnoreCase("Standard")) {
          monthlyRate = 1200;
      } else {
          monthlyRate = 1500;
      }
      return monthlyRate * duration;
  }

  public void checkSpecialOffer() {
      if (duration >= 12) {
          System.out.println("Special Offer: 1 month free extension!");
      } else {
          System.out.println("No special offers available.");
      }
  }

  public void displayDetails() {
      System.out.println("Member Name: " + memberName);
      System.out.println("Membership Type: " + membershipType);
      System.out.println("Duration: " + duration + " months");
      System.out.println("Total Fee: ₱" + calculateMembershipFee());
  }
}
