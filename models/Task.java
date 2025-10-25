package models;

import java.io.Serializable;
import java.time.LocalTime;

public class Task implements Serializable {
    public enum Status { PENDING, IN_PROGRESS, COMPLETED }

    private String name;
    private LocalTime startTime;
    private LocalTime endTime;
    private Status status;

    public Task(String name, LocalTime startTime, LocalTime endTime) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = Status.PENDING;
    }

    public String getName() { return name; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return name + " | " + startTime + " | " + endTime + " | " + status;
    }
}
