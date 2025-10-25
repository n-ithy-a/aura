package models;

import java.io.Serializable;
import java.time.LocalTime;

public class Goal implements Serializable {
    public enum Status { PENDING, IN_PROGRESS, COMPLETED }

    private String task;
    private String affirmation;
    private Status status;
    private LocalTime startTime;
    private LocalTime endTime;

    public Goal(String task, String affirmation, LocalTime startTime, LocalTime endTime) {
        this.task = task;
        this.affirmation = affirmation;
        this.status = Status.PENDING;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getTask() { return task; }
    public String getAffirmation() { return affirmation; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }

    @Override
    public String toString() {
        return "[" + status + "] " + task + " (" + startTime + " - " + endTime + ") - " + affirmation;
    }
}
