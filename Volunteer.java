public class Volunteer extends Member {

    private final String team;

    public Volunteer(String name, String id, String team) {
        super(name, id, "Volunteer");
        this.team = team;
    }

    public String getTeam() {
        return team;
    }

    @Override
    public String getWork() {
        return "Helps the " + team + " team during events";
    }

    @Override
    public void handleEvent(String eventName) {
        System.out.println(getName() + " is helping with setup for " + eventName + " (" + team + " team).");
    }
}
