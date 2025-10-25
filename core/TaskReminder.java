package core;

import models.Task;
import java.time.LocalTime;
import java.util.Scanner;

public class TaskReminder {
    private TimeManager timeManager;
    private Scanner scanner;
    
    public TaskReminder() {
        this.timeManager = new TimeManager();
        this.scanner = new Scanner(System.in);
    }
    
    // Send pre-task reminder
    public void sendPreTaskReminder(Task task) {
        System.out.println("\n🔔 PRE-TASK REMINDER");
        System.out.println("==================================================");
        System.out.println("⏰ Task: " + task.getName());
        System.out.println("🕐 Starts at: " + task.getStartTime());
        System.out.println("⏳ Time remaining: " + timeManager.getTimeUntilTask(task.getStartTime()));
        System.out.println("📋 Current time: " + timeManager.getFormattedCurrentTime());
        System.out.println("==================================================\n");
    }
    
    // Send task start notification
    public void sendTaskStartNotification(Task task) {
        System.out.println("\n🚀 TASK STARTING NOW!");
        System.out.println("==================================================");
        System.out.println("📝 Task: " + task.getName());
        System.out.println("⏰ Start time: " + task.getStartTime());
        System.out.println("🕐 End time: " + task.getEndTime());
        System.out.println("📋 Current time: " + timeManager.getFormattedCurrentTime());
        System.out.println("==================================================\n");
    }
    
    // Send middle of task reminder
    public void sendMiddleTaskReminder(Task task) {
        System.out.println("\n⏰ MIDDLE OF TASK REMINDER");
        System.out.println("==================================================");
        System.out.println("📝 Task: " + task.getName());
        System.out.println("⏰ Started at: " + task.getStartTime());
        System.out.println("🕐 Ends at: " + task.getEndTime());
        System.out.println("📋 Current time: " + timeManager.getFormattedCurrentTime());
        System.out.println("❓ How is your progress on '" + task.getName() + "'? (good/slow/blocked)");
        
        String progress = scanner.nextLine().toLowerCase();
        handleProgressResponse(task, progress);
    }
    
    // Send progress check during task
    public void sendProgressCheck(Task task) {
        System.out.println("\n📊 PROGRESS CHECK");
        System.out.println("==================================================");
        System.out.println("📝 Current Task: " + task.getName());
        System.out.println("⏰ Started at: " + task.getStartTime());
        System.out.println("🕐 Ends at: " + task.getEndTime());
        System.out.println("📋 Current time: " + timeManager.getFormattedCurrentTime());
        System.out.println("❓ How is your progress on '" + task.getName() + "'? (good/slow/blocked)");
        
        String progress = scanner.nextLine().toLowerCase();
        handleProgressResponse(task, progress);
    }
    
    // Handle progress response
    private void handleProgressResponse(Task task, String progress) {
        switch (progress) {
            case "good":
                System.out.println("🎉 Great! Keep up the excellent work on '" + task.getName() + "'!");
                break;
            case "slow":
                System.out.println("🐌 No worries! Take your time with '" + task.getName() + "'. You've got this!");
                break;
            case "blocked":
                System.out.println("🚧 Need help with '" + task.getName() + "'? Consider taking a break or asking for assistance.");
                break;
            default:
                System.out.println("💪 Keep pushing forward with '" + task.getName() + "'!");
        }
        System.out.println("==================================================\n");
    }
    
    // Send task completion prompt
    public void sendTaskCompletionPrompt(Task task) {
        System.out.println("\n⏰ TASK TIME ENDED");
        System.out.println("==================================================");
        System.out.println("📝 Task: " + task.getName());
        System.out.println("🕐 End time: " + task.getEndTime());
        System.out.println("📋 Current time: " + timeManager.getFormattedCurrentTime());
        System.out.println("❓ Did you complete '" + task.getName() + "'? (yes/no)");
        
        String completed = scanner.nextLine().toLowerCase();
        if (completed.equals("yes")) {
            task.setStatus(Task.Status.COMPLETED);
            System.out.println("🎉 Congratulations! You completed '" + task.getName() + "'!");
        } else {
            System.out.println("📝 '" + task.getName() + "' marked as in progress. You can continue working on it!");
        }
        System.out.println("==================================================\n");
    }
    
    // Close scanner
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}