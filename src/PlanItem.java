public class PlanItem {

    protected String title;
    protected int daysLeft;
    protected int estimatedHours;
    protected boolean completed;

    public PlanItem(String title, int daysLeft, int estimatedHours) {
        this.title = title;
        this.daysLeft = daysLeft;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    public void markCompleted() {
        completed = true;
    }

    public int calculateUrgency() {
        return daysLeft; // базовая логика
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Days left: " + daysLeft);
        System.out.println("Estimated hours: " + estimatedHours);
        System.out.println("Completed: " + completed);
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }
}