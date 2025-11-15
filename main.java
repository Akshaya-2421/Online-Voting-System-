import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        VotingSystem votingSystem = new VotingSystem();
        votingSystem.loadData(); // load voters & candidates from files

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= ONLINE VOTING SYSTEM =========");
            System.out.println("1. Admin Login");
            System.out.println("2. Voter Login");
            System.out.println("3. Register as Voter");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    votingSystem.adminMenu();
                    break;
                case 2:
                    votingSystem.voterMenu();
                    break;
                case 3:
                    votingSystem.registerVoter();
                    break;
                case 4:
                    votingSystem.saveData();
                    System.out.println("Thank you for using the system!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
