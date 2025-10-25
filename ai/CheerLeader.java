package ai;

public class CheerLeader implements Motivator {
    @Override
    public void motivate(String progressLevel) {
        switch (progressLevel) {
            case "HIGH":
                System.out.println("🔥 You’re crushing your goals! Keep going!");
                break;
            case "MEDIUM":
                System.out.println("💪 You’re doing well! A little more effort and you’ll get there.");
                break;
            default:
                System.out.println("🚀 Don’t lose focus now! Remember your morning affirmation!");
        }
    }
}
