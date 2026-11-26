
import java.util.List;

public class Player extends TournamentEntity {
    private String ign;
    private String role;
    private static final List<String> validRoles = List.of("gold", "exp", "mid", "jungle", "roam");

    public Player(String id, String name, String ign, String role) {
        super(id, name);
        String normalizedRole = (role == null) ? "" : role.trim().toLowerCase();
        if (!validRoles.contains(normalizedRole)) {
            throw new IllegalArgumentException("Role tidak valid: '" + role + "'. Pilihan: " + validRoles);
        }
        this.role = normalizedRole;
        this.ign = ign;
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