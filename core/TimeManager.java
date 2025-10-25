package core;

import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;

public class TimeManager {
    private static final int REMINDER_MINUTES = 1;
    
    public TimeManager() {}
    
    // Get current time
    public LocalTime getCurrentTime() {
        return LocalTime.now();
    }
    
    // Check if it's time for pre-task reminder (10 minutes before)
    public boolean isReminderTime(LocalTime taskStartTime) {
        LocalTime currentTime = getCurrentTime();
        LocalTime reminderTime = taskStartTime.minusMinutes(REMINDER_MINUTES);
        
        // Check if current time is within 1 minute of reminder time
        return currentTime.isAfter(reminderTime.minusMinutes(1)) && 
               currentTime.isBefore(reminderTime.plusMinutes(1));
    }
    
    // Check if task should start now
    public boolean isTaskStartTime(LocalTime taskStartTime) {
        LocalTime currentTime = getCurrentTime();
        
        // Check if current time is within 1 minute of start time
        return currentTime.isAfter(taskStartTime.minusMinutes(1)) && 
               currentTime.isBefore(taskStartTime.plusMinutes(1));
    }
    
    // Check if it's middle of the task
    public boolean isMiddleOfTask(LocalTime taskStartTime, LocalTime taskEndTime) {
        LocalTime currentTime = getCurrentTime();
        
        // Calculate middle time of task
        long durationMinutes = Duration.between(taskStartTime, taskEndTime).toMinutes();
        LocalTime middleTime = taskStartTime.plusMinutes(durationMinutes / 2);
        
        // Check if current time is within 1 minute of middle time
        return currentTime.isAfter(middleTime.minusMinutes(1)) && 
               currentTime.isBefore(middleTime.plusMinutes(1));
    }
    
    // Check if task is in progress
    public boolean isTaskInProgress(LocalTime taskStartTime, LocalTime taskEndTime) {
        LocalTime currentTime = getCurrentTime();
        return currentTime.isAfter(taskStartTime) && currentTime.isBefore(taskEndTime);
    }
    
    // Check if task time is over
    public boolean isTaskTimeOver(LocalTime taskEndTime) {
        LocalTime currentTime = getCurrentTime();
        
        // Check if current time is within 1 minute of end time
        return currentTime.isAfter(taskEndTime.minusMinutes(1)) && 
               currentTime.isBefore(taskEndTime.plusMinutes(1));
    }
    
    // Get time remaining until task starts
    public String getTimeUntilTask(LocalTime taskStartTime) {
        LocalTime currentTime = getCurrentTime();
        if (currentTime.isBefore(taskStartTime)) {
            long minutes = Duration.between(currentTime, taskStartTime).toMinutes();
            return minutes + " minutes";
        }
        return "Task time has passed";
    }
    
    // Get formatted current time
    public String getFormattedCurrentTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
    
    // Debug method
    public void debugTimeInfo(LocalTime taskStartTime, LocalTime taskEndTime) {
        LocalTime currentTime = getCurrentTime();
        long durationMinutes = Duration.between(taskStartTime, taskEndTime).toMinutes();
        LocalTime middleTime = taskStartTime.plusMinutes(durationMinutes / 2);
        
        System.out.println("🔍 DEBUG INFO:");
        System.out.println("Current time: " + currentTime);
        System.out.println("Task start: " + taskStartTime);
        System.out.println("Task end: " + taskEndTime);
        System.out.println("Middle time: " + middleTime);
        System.out.println("Reminder time: " + taskStartTime.minusMinutes(10));
        System.out.println("Is reminder time: " + isReminderTime(taskStartTime));
        System.out.println("Is start time: " + isTaskStartTime(taskStartTime));
        System.out.println("Is middle time: " + isMiddleOfTask(taskStartTime, taskEndTime));
        System.out.println("Is end time: " + isTaskTimeOver(taskEndTime));
        System.out.println("==================================================");
    }
}