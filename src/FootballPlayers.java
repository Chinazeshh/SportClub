public class FootballPlayers extends Athlete {
    private int goals;
    private String position;

    public FootballPlayers(String name, int age, Sport sport, int goals, String position) {
        super(name, age, sport);
        this.goals = goals;
        this.position = position;
    }

    public int getGoals() {
        return goals;
    }
    public String getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return super.toString() + ", Position: " + position + ", Goals: " + goals;
    }
}
