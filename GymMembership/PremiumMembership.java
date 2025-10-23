package GymMembership;

public class PremiumMembership extends GymMembership {
  private boolean hasPersonalTrainer;
  private boolean hasSpaAccess;

  public PremiumMembership(String memberName, int duration, boolean hasPersonalTrainer, boolean hasSpaAccess) {
    super(memberName, "Premium", duration);
    this.hasPersonalTrainer = hasPersonalTrainer;
    this.hasSpaAccess = hasSpaAccess;
  }

  @Override
  public double calculateMembershipFee() {
    double baseFee = super.calculateMembershipFee();
    if (hasPersonalTrainer) {
      baseFee += 2000 * duration;
    }
    if (hasSpaAccess) {
      baseFee += 1000 * duration;
    }
    return baseFee;
  }

  @Override
  public void displayDetails() {
    super.displayDetails();
    System.out.println("Personal Trainer: " + (hasPersonalTrainer ? "Yes" : "No"));
    System.out.println("Spa Access: " + (hasSpaAccess ? "Yes" : "No"));
  }
}
