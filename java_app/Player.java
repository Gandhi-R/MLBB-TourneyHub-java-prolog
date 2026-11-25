
import java.util.List;

public class Player extends TournamentEntity {
    private String ign;
    private String id;
    private String name;
    private String role;
    private static final List<String> validRoles = List.of("gold", "exp", "mid", "jungle", "roam");

    public Player(String id, String name, String ign, String role) {
        super(id, name);
        this.id = id;
        this.name = name;
        this.ign = ign;
        if (!validRoles.contains(role)) {
            throw new IllegalArgumentException("Invalid player role");
        }
        this.role=role;
        this.ign=ign;
    }
    public String getIgn() {
        return ign;
    }
    public String getRole() {
        return role;
    }

    @Override
    public String getSummary() {
        return String.format("[Player %s] %s (IGN: %s | Role: %s)", id, name, ign, role.toUpperCase());
    }
}