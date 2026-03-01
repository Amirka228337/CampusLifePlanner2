public class ClubEvent extends PlanItem {

    public ClubEvent(String title, int daysLeft, int estimatedHours) {
        super(title, daysLeft, estimatedHours);
    }

    @Override
    public int calculateUrgency() {
        return daysLeft;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Club Event]");
        super.displayInfo();
        System.out.println("Urgency: " + calculateUrgency());
        System.out.println();
    }
}