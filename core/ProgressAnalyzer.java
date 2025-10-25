package core;

import models.Goal;
import ai.Motivator;
import ai.CheerLeader;
import java.util.ArrayList;

public class ProgressAnalyzer {
    private Motivator motivator;

    public ProgressAnalyzer() {
        this.motivator = new CheerLeader();
    }

    public void analyze(ArrayList<Goal> goals) {
        if (goals.isEmpty()) {
            System.out.println("No goals to analyze.");
            return;
        }

        // Count tasks that are COMPLETED
        long completed = goals.stream()
                .filter(g -> g.getStatus() == Goal.Status.COMPLETED)
                .count();

        double ratio = (double) completed / goals.size();

        String level;
        if (ratio >= 0.8) {
            level = "HIGH";
        } else if (ratio >= 0.4) {
            level = "MEDIUM";
        } else {
            level = "LOW";
        }

        motivator.motivate(level);
    }
}
