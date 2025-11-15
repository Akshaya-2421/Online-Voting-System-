import java.io.Serializable;

public class Voter implements Serializable {
    private String username;
    private String password;
    private boolean voted;

    public Voter(String username, String password) {
        this.username = username;
        this.password = password;
        this.voted = false;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public boolean hasVoted() { return voted; }

    public void setVoted(boolean voted) {
        this.voted = voted;
    }
}
