package GymMembership;

public class GymMembershipMain {
  public static void main(String[] args) {
    GymMembership basic = new GymMembership("Mark Santos", "Standard", 6);
    PremiumMembership premium = new PremiumMembership("Anna Reyes", 12, true, true);

    System.out.println("=== Basic Membership Details ===");
    basic.displayDetails();
    basic.checkSpecialOffer();

    System.out.println("\n=== Premium Membership Details ===");
    premium.displayDetails();
    premium.checkSpecialOffer();
  }
}
