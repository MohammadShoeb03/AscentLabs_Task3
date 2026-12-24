public class CampusClubManager {

    public static void main(String[] args) {

        Member[] members = new Member[4];
        members[0] = new President("Shoeb", "C01");
        members[1] = new Treasurer("Faizan", "C02", 5000);
        members[2] = new Volunteer("Sameer", "C03", "Decoration");
        members[3] = new Volunteer("Aman", "C04", "Stage");

        System.out.println("CLUB MEMBERS");
        System.out.println("------------");

        for (Member m : members) {
            m.showDetails();
            System.out.println("------------------------");
        }

        System.out.println("Total members: " + members.length);

        System.out.println("\nBUDGET CHECK");
        System.out.println("------------");
        members[0].approveBudget(8000);
        members[1].approveBudget(3000);
        members[1].approveBudget(8000);
        members[2].approveBudget(1000);

        System.out.println("\nEVENT CHECK");
        System.out.println("-----------");
        for (Member m : members) {
            m.handleEvent("Coding Workshop");
        }
    }
}
