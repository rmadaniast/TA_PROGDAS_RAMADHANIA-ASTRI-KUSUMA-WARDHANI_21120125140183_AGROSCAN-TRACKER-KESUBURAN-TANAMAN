import java.util.ArrayList;

public class ReminderManager {
    private ArrayList<String> reminders = new ArrayList<>();

    public void addReminder(String reminder) {
        reminders.add(reminder);
    }

    public ArrayList<String> getReminders() {
        return reminders;
    }
}
