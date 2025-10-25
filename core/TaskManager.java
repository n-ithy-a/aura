@Override
public void run() {
    System.out.println("🕐 Time-based task monitoring started!");
    System.out.println("📋 Current time: " + timeManager.getFormattedCurrentTime());
    
    while (true) {
        for (Task task : tasks) {
            if (task.getStatus() == Task.Status.COMPLETED) continue;
            
            System.out.println("\n🔍 Checking: " + task.getName());
            timeManager.showTimeInfo(task.getStartTime(), task.getEndTime());
            
            // 1. Pre-task reminder (10 minutes before)
            if (timeManager.isReminderTime(task.getStartTime())) {
                System.out.println("🔔 SENDING 10-MINUTE REMINDER!");
                taskReminder.sendPreTaskReminder(task);
            }
            
            // 2. Task start notification
            if (timeManager.isTaskStartTime(task.getStartTime()) && 
                task.getStatus() == Task.Status.PENDING) {
                System.out.println("🚀 STARTING TASK NOW!");
                task.setStatus(Task.Status.IN_PROGRESS);
                taskReminder.sendTaskStartNotification(task);
                saveTasks();
            }
            
            // 3. Middle of task reminder
            if (timeManager.isMiddleOfTask(task.getStartTime(), task.getEndTime()) && 
                task.getStatus() == Task.Status.IN_PROGRESS) {
                System.out.println("⏰ SENDING MIDDLE REMINDER!");
                taskReminder.sendMiddleTaskReminder(task);
            }
            
            // 4. Task completion prompt
            if (timeManager.isTaskTimeOver(task.getEndTime()) && 
                task.getStatus() == Task.Status.IN_PROGRESS) {
                System.out.println("🏁 TASK TIME ENDED!");
                taskReminder.sendTaskCompletionPrompt(task);
                saveTasks();
            }
        }
        
        try { 
            Thread.sleep(2000); // Check every 2 seconds for maximum responsiveness
        } catch (InterruptedException e) { 
            e.printStackTrace(); 
        }
    }
}