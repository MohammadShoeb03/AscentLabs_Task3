public abstract class Member {

    private final String name;
    private final String id;
    private final String role;

    public Member(String name, String id, String role) {
        this.name = name;
        this.id = id;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public abstract String getWork();

    public void approveBudget(int amount) {
        System.out.println(name + " (" + role + ") cannot approve budget.");
    }

    public void handleEvent(String eventName) {
        System.out.println(name + " (" + role + ") cannot manage " + eventName + ".");
    }

    public void showDetails() {
        System.out.println(id + " | " + name + " | " + role);
        System.out.println("Work: " + getWork());
    }
}
