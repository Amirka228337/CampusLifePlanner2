public class Assignment extends PlanItem {

    public Assignment(String title, int daysLeft, int estimatedHours) {
        super(title, daysLeft, estimatedHours);
    }

    @Override
    public int calculateUrgency() {
        return daysLeft * 2; // более срочно
    }

    @Override
    public void displayInfo() {
        System.out.println("[Assignment]");
        super.displayInfo();
        System.out.println("Urgency: " + calculateUrgency());
        System.out.println();
    }
}