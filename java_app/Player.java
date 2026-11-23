
import java.util.List;

public class Player {
    private String ign;
    private String role;
    private static final List<String> validRoles = List.of("Tank", "Fighter", "Assassin", "Mage", "Marksman", "Support");

    public Player(String ign, String role) {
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