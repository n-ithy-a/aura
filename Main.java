import models.*;
import core.*;
import java.io.*;
import java.time.LocalTime;
import java.util.*;

public class Main {

    private static final String FILE_NAME = "userData.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User("Student");

        System.out.println("🌅 Welcome to AURA – Your AI Productivity Companion!");
        System.out.println("Enter your daily goals (type 'done' to finish):");

        // Input goals
        while (true) {
            System.out.print("> ");
            String task = sc.nextLine();
            if (task.equalsIgnoreCase("done")) break;

            LocalTime startTime = null;
            LocalTime endTime = null;

            while (startTime == null) {
                try {
                    System.out.print("Enter start time (HH:MM, 24-hour format): ");
                    startTime = LocalTime.parse(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("❌ Invalid format. Use HH:MM");
                }
            }

            while (endTime == null) {
                try {
                    System.out.print("Enter end time (HH:MM, 24-hour format): ");
                    endTime = LocalTime.parse(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("❌ Invalid format. Use HH:MM");
                }
            }

            user.addGoal(new Goal(task, "", startTime, endTime));
        }

        saveUserData(user);
        System.out.println("\n✅ Goals saved! Generating your schedule...\n");
        generateSchedule(user.getGoals());

        // Start task timer thread
        new TaskManager("DailySchedule.txt").start();

        // Keep main thread alive
        while (true) {
            try { Thread.sleep(1000); } 
            catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    private static void saveUserData(User user) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(user);
        } catch (IOException e) {
            System.out.println("Error saving user data: " + e.getMessage());
        }
    }

    private static void generateSchedule(ArrayList<Goal> goals) {
        try (PrintWriter writer = new PrintWriter("DailySchedule.txt")) {
            writer.println("Task | Start | End | Status");
            for (Goal g : goals) {
                writer.println(g.getTask() + " | " + g.getStartTime() + " | " + g.getEndTime() + " | " + g.getStatus());
            }
            System.out.println("📄 Daily schedule saved to DailySchedule.txt");
        } catch (Exception e) {
            System.out.println("Error writing schedule: " + e.getMessage());
        }
    }
}
