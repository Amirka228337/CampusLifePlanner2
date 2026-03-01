import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("Math Homework", 3, 5));
        items.add(new ExamPreparation("Java Exam", 5, 10));
        items.add(new ClubEvent("Chess Club Meeting", 2, 2));

        // Печать всех элементов
        for (PlanItem item : items) {
            item.displayInfo();  // полиморфизм
        }

        // Отметим одно как выполненное
        items.get(0).markCompleted();

        System.out.println("After completing first task:\n");

        for (PlanItem item : items) {
            item.displayInfo();
        }

        // Подсчёт общего времени
        int totalHours = 0;
        for (PlanItem item : items) {
            totalHours += item.getEstimatedHours();
        }

        System.out.println("Total remaining hours: " + totalHours);

        // Самый срочный
        PlanItem mostUrgent = items.get(0);
        for (PlanItem item : items) {
            if (item.calculateUrgency() > mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }

        System.out.println("Most urgent task:");
        mostUrgent.displayInfo();
    }
}