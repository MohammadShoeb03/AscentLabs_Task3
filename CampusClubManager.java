
import java.util.ArrayList;
import java.util.Scanner;

public class CampusClubManager {

    public static Member createMember(Scanner sc) {

        System.out.print("Enter member name: ");
        String name = sc.nextLine();

        System.out.print("Enter member ID: ");
        String id = sc.nextLine();

        System.out.println("\nSelect role:");
        System.out.println("1. President");
        System.out.println("2. Treasurer");
        System.out.println("3. Volunteer");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                return new President(name, id);

            case 2:
                System.out.print("Enter budget limit: ");
                int limit = sc.nextInt();
                sc.nextLine();

                if (limit < 0) {
                    System.out.println("Invalid budget limit.");
                    return null;
                }

                return new Treasurer(name, id, limit);

            case 3:
                System.out.print("Enter team: ");
                String team = sc.nextLine();

                return new Volunteer(name, id, team);

            default:
                System.out.println("Invalid role choice.");
                return null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Member> members = new ArrayList<>();

        System.out.println("CAMPUS CLUB MANAGER");
        System.out.println("-------------------");

        System.out.print("Enter number of members: ");
        int count = sc.nextInt();
        sc.nextLine();

        if (count <= 0) {
            System.out.println("Invalid number of members.");
            sc.close();
            return;
        }

        int i = 1;

        while (i <= count) {

            System.out.println("\nAdding member " + i);

            Member member = createMember(sc);

            if (member != null) {
                members.add(member);
                System.out.println("Member added successfully!");
                i++;
            }
        }

        System.out.println("\nCLUB MEMBERS");
        System.out.println("------------");

        for (Member m : members) {
            m.showDetails();
            System.out.println("------------------------");
        }

        System.out.println("Total members: " + members.size());

        System.out.println("\nBUDGET CHECK");

        System.out.println("------------");

        System.out.print("Enter budget amount: ");
        int amount = sc.nextInt();

        for (Member m : members) {
            m.approveBudget(amount);
        }

        sc.nextLine();

        System.out.println("\nEVENT CHECK");
        System.out.println("-----------");

        System.out.print("Enter event name: ");
        String eventName = sc.nextLine();

        for (Member m : members) {
            m.handleEvent(eventName);
        }

        sc.close();
    }
}
