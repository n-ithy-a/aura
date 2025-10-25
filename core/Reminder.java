package core;
import java.util.*;

public class Reminder {
    public void startReminders() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                System.out.println("⏰ Reminder: Stay on track and review your goals!");
            }
        }, 0, 30 * 1000); // every 30 seconds for testing
    }
}
