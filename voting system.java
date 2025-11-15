import java.io.*;
import java.util.*;

public class VotingSystem {
    private List<Candidate> candidates = new ArrayList<>();
    private List<Voter> voters = new ArrayList<>();

    private final String ADMIN_USER = "admin";
    private final String ADMIN_PASS = "admin123";

    Scanner sc = new Scanner(System.in);

    // ---------------- LOAD / SAVE DATA ----------------
    public void loadData() {
        candidates = load("candidates.dat");
        voters = load("voters.dat");

        if (candidates == null) candidates = new ArrayList<>();
        if (voters == null) voters = new ArrayList<>();
    }

    public void saveData() {
        save(candidates, "candidates.dat");
        save(voters, "voters.dat");
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> load(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            return null;
        }
    }

    private <T> void save(List<T> list, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    // ---------------- ADMIN MENU ----------------
    public void adminMenu() {
        System.out.print("Enter Admin Username: ");
        String user = sc.next();
        System.out.print("Enter Admin Password: ");
        String pass = sc.next();

        if (!user.equals(ADMIN_USER) || !pass.equals(ADMIN_PASS)) {
            System.out.println("Invalid credentials!");
            return;
        }

        while (true) {
            System.out.println("\n---- ADMIN PANEL ----");
            System.out.println("1. Add Candidate");
            System.out.println("2. View Candidates");
            System.out.println("3. View Results");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: addCandidate(); break;
                case 2: viewCandidates(); break;
                case 3: showResults(); break;
                case 4: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void addCandidate() {
        System.out.print("Enter candidate name: ");
        String name = sc.next();
        candidates.add(new Candidate(name));
        System.out.println("Candidate added successfully.");
    }

    private void viewCandidates() {
        System.out.println("\nCandidates:");
        for (Candidate c : candidates) {
            System.out.println("- " + c.getName());
        }
    }

    private void showResults() {
        System.out.println("\n---- RESULTS ----");
        for (Candidate c : candidates) {
            System.out.println(c.getName() + " : " + c.getVotes() + " votes");
        }
    }

    // ---------------- VOTER MENU ----------------
    public void voterMenu() {
        System.out.print("Enter Username: ");
        String user = sc.next();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        Voter voter = null;
        for (Voter v : voters) {
            if (v.getUsername().equals(user) && v.getPassword().equals(pass)) {
                voter = v;
                break;
            }
        }

        if (voter == null) {
            System.out.println("Invalid username or password.");
            return;
        }

        if (voter.hasVoted()) {
            System.out.println("You have already voted.");
            return;
        }

        System.out.println("\n---- CAST YOUR VOTE ----");
        for (int i = 0; i < candidates.size(); i++) {
            System.out.println((i + 1) + ". " + candidates.get(i).getName());
        }

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > candidates.size()) {
            System.out.println("Invalid vote.");
            return;
        }

        candidates.get(choice - 1).addVote();
        voter.setVoted(true);
        System.out.println("Vote cast successfully!");
    }

    // ---------------- REGISTER VOTER ----------------
    public void registerVoter() {
        System.out.print("Enter new username: ");
        String user = sc.next();

        for (Voter v : voters) {
            if (v.getUsername().equals(user)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        System.out.print("Enter password: ");
        String pass = sc.next();

        voters.add(new Voter(user, pass));
        System.out.println("Voter registered successfully.");
    }
}
