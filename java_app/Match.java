package PROJEK_PEMLAN_MLBB_TourneyHub.java_app;

public class Match {
    private String matchID;
    private String TeamA;
    private String TeamB;
    private int ScoreA;
    private int ScoreB;
    private boolean isCompleted;

    public Match(String matchID, String teamA, String teamB) {
        if(teamA.getId().equals(teamB.getId())) {
            throw new IllegalArgumentException("Tim tidak bisa bertanding melawan dirinya sendiri");
        }
        this.matchID = matchID;
        this.TeamA = teamA;
        this.TeamB = teamB;
        this.ScoreA = 0;
        this.ScoreB = 0;
        this.isCompleted = false;
    }

    public void sethResult(int scoreA, int scoreB) {
        if (isCompleted) {
            throw new IllegalStateException("Match " + MatchID + " sudah selesai dicatat!");
        }
        boolean validWinA=(scoreA==2 && (scoreB==0 || scoreB==1));
        boolean validWinB=(scoreB==2 && (scoreA==0 || scoreA==1));
        if(!validWinA && !validWinB) {
            throw new IllegalArgumentException("Skor B03 tidak valid untuk kemenangan");
        }
        this.ScoreA = scoreA;
        this.ScoreB = scoreB;
        this.isCompleted = true;

        if(scoreA > scoreB) {
            TeamA.recordWin();
            TeamB.recordLoss();
        } else {
            TeamB.recordWin();
            TeamA.recordLoss();
        }
    }

    public Team getWinner() {
        if (!isCompleted) return null;
        return ScoreA > ScoreB ? TeamA : TeamB;
    }
    public Team getLoser() {
        if (!isCompleted) return null;
        return ScoreA < ScoreB ? TeamA : TeamB;
    }

    public boolean isCompleted(){return isCompleted;}
    public String getmatchId(){return matchID;}
    
}
