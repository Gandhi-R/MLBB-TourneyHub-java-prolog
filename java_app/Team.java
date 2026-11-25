
import java.util.List;
import java.util.ArrayList;

public class Team extends TournamentEntity implements Scorable {
    private String wins;
    private String losses;
    private boolean isActive;
    private List<Player> roster;


    public Team(String id, String name) {
        super(id, name);
        this.wins = "0";
        this.losses = "0";
        this.isActive = true;
        this.roster = new ArrayList<>();
    }

    public void addPlayer(Player p) throws TournamentFullException {
        if (roster.size() >= 5) {
            throw new TournamentFullException("Roster tim " + name + " sudah penuh (maksimal 5 pemain).");
        }
        boolean roleExists = roster.stream().anyMatch(existing -> existing.getRole().equals(p.getRole()));
        if (roleExists) {
            throw new IllegalArgumentException("Role " + p.getRole() + " sudah ada di roster tim " + name + ".");
        }
        roster.add(p);
    }
    public boolean isRosterComplete() {
        return roster.size() == 5;
    }
    public String getPointBracket(){
        return calculate_points()>=3 ? "Upper Bracket" : "Lower Bracket";
    }

    public boolean isActive() {
        return isActive;
    }

    public List<Player> getRoster() {
        return roster;
    }

    @Override 
    public int calculate_points() {
        return Integer.parseInt(wins) * win_points;
    }  
    @Override  
    public void recordWin() {
        wins = String.valueOf(Integer.parseInt(wins) + 1);
    }
    @Override 
    public void recordLoss() {
        losses = String.valueOf(Integer.parseInt(losses) + 1);
    }
    @Override
    public String getSummary() {
        return String.format("[Team %s] %s | Poin: %d (%dW-%dL) | Roster: %d/5 | Bracket: %s",
                id, name, calculate_points(), wins, losses, roster.size(), getPointBracket().toUpperCase());
    }

}
