public class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int daysLeft, int estimatedHours) {
        super(title, daysLeft, estimatedHours);
    }

    @Override
    public int calculateUrgency() {
        return daysLeft == 0 ? 100 : 50 / daysLeft;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Exam Preparation]");
        super.displayInfo();
        System.out.println("Urgency: " + calculateUrgency());
        System.out.println();
    }
}