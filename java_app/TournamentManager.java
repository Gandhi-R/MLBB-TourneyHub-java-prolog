
import java.util.*;
import java.util.stream.Collectors;

public class TournamentManager {
    private static final int MAX_TEAMS = 8;
    private Map<String, Team> teams = new LinkedHashMap<>();
    private List<Match> matches = new ArrayList<>();

    public void registerTeam(Team team) throws TournamentFullException {
        if (teams.size() >= MAX_TEAMS) {
            throw new TournamentFullException("Kuota turnamen penuh! Maksimal " + MAX_TEAMS + " tim.");
        }
        if (teams.containsKey(team.getId())) {
            throw new IllegalArgumentException("Tim dengan ID " + team.getId() + " sudah terdaftar.");
        }
        teams.put(team.getId(), team);
    }

    public Team getTeam(String id) {
        Team t = teams.get(id.toUpperCase());
        if (t == null) {
            throw new NoSuchElementException("Tim dengan ID " + id + " tidak ditemukan.");
        }
        return t;
    }

    public void recordMatch(String matchId, String idA, String idB, int scoreA, int scoreB) {
        Team tA = getTeam(idA);
        Team tB = getTeam(idB);
        if (!tA.isRosterComplete() || !tB.isRosterComplete()) {
            throw new IllegalArgumentException("Kedua tim wajib memiliki 5 pemain lengkap sebelum bertanding!");
        }
        for (Match existing : matches) {
            if (existing.getMatchId().equals(matchId)) {
                throw new IllegalArgumentException("Match dengan ID " + matchId + " sudah tercatat.");
            }
        }
        Match m = new Match(matchId, tA, tB);
        m.setResult(scoreA, scoreB);
        matches.add(m);
    }

    // Stream/Lambda 1: Mengurutkan klasemen dari poin tertinggi
    public List<Team> getLeaderboard() {
        return teams.values().stream()
                .sorted(Comparator.comparingInt(Team::calculate_points).reversed())
                .collect(Collectors.toList());
    }

    // Stream/Lambda 2: Memfilter tim yang lolos playoff (minimal 6 poin / 2x
    // menang)
    public List<Team> getPlayoffQualifiers() {
        return teams.values().stream()
                .filter(t -> t.calculate_points() >= 6)
                .collect(Collectors.toList());
    }

    // Polymorphism demo: Menggabungkan Team dan Player dalam satu
    // List<TournamentEntity>
    public void printAllEntitiesSummary() {
        List<TournamentEntity> entities = new ArrayList<>();
        for (Team t : teams.values()) {
            entities.add(t);
            entities.addAll(t.getRoster());
        }
        entities.forEach(e -> System.out.println(e.getSummary()));
    }

    // Ekspor Fakta ke format Prolog agar sinkron
    public String exportPrologFacts() {
        StringBuilder sb = new StringBuilder();
        sb.append("% --- FAKTA HASIL EKSPOR JAVA ---\n");
        for (Team t : teams.values()) {
            String pId = t.getId().toLowerCase();
            sb.append(String.format("team_status(%s, %s).\n", pId, t.isActive() ? "active" : "inactive"));
            if (t.isRosterComplete()) {
                sb.append(String.format("roster_complete(%s).\n", pId));
            }
            String bracket = t.getPointBracket().startsWith("Upper") ? "high" : "low";
            sb.append(String.format("bracket(%s, %s).\n", pId, bracket));
        }
        sb.append("\n");
        for (Match m : matches) {
            if (m.isCompleted()) {
                sb.append(String.format("defeated(%s, %s).\n",
                        m.getWinner().getId().toLowerCase(),
                        m.getLoser().getId().toLowerCase()));
            }
        }
        return sb.toString();
    }
}
