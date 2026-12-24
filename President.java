public class President extends Member {

    public President(String name, String id) {
        super(name, id, "President");
    }

    @Override
    public String getWork() {
        return "Leads the club and handles final decisions";
    }

    @Override
    public void approveBudget(int amount) {
        if (amount <= 0) {
            System.out.println("Amount should be more than 0.");
            return;
        }
        System.out.println(getName() + " approved Rs. " + amount + " for the club.");
    }

    @Override
    public void handleEvent(String eventName) {
        System.out.println(getName() + " is leading the event: " + eventName);
    }
}
