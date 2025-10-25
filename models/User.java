package models;
import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable {
    private String name;
    private ArrayList<Goal> goals;

    public User(String name) {
        this.name = name;
        this.goals = new ArrayList<>();
    }

    public void addGoal(Goal goal) { goals.add(goal); }
    public ArrayList<Goal> getGoals() { return goals; }
    public String getName() { return name; }
}
