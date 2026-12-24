public class Treasurer extends Member {

    private final int limit;

    public Treasurer(String name, String id, int limit) {
        super(name, id, "Treasurer");
        if (limit < 0) {
            throw new IllegalArgumentException("Limit cannot be negative.");
        }
        this.limit = limit;
    }

    public int getLimit() {
        return limit;
    }

    @Override
    public String getWork() {
        return "Manages club money and bills (limit Rs. " + limit + ")";
    }

    @Override
    public void approveBudget(int amount) {
        if (amount <= 0) {
            System.out.println("Amount should be more than 0.");
            return;
        }

        if (amount <= limit) {
            System.out.println(getName() + " approved Rs. " + amount + ".");
        }
        else {
            System.out.println(getName() + " cannot approve Rs. " + amount + ". Limit is Rs. " + limit + ", ask President.");
        }
    }
}

