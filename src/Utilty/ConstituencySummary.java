package Utilty;
import java.util.Map;

public class ConstituencySummary {

    private String constituency;
    private Map<String, Integer> totalVotes; 
    private int totalVoteCount;
    private int totalRegistered;
    private String winnerParty;
    private int winningMargin;

    public ConstituencySummary(String constituency,
                               Map<String, Integer> totalVotes,
                               int totalVoteCount,
                               int totalRegistered) {

        this.constituency = constituency;
        this.totalVotes = totalVotes;
        this.totalVoteCount = totalVoteCount;
        this.totalRegistered = totalRegistered;

        computeWinner(); 
    }

    // ---------- Getters ----------
    public String getConstituency() {
        return constituency;
    }

    public Map<String, Integer> getTotalVotes() {
        return totalVotes;
    }

    public int getTotalVoteCount() {
        return totalVoteCount;
    }

    public int getTotalRegistered() {
        return totalRegistered;
    }

    public String getWinnerParty() {
        return winnerParty;
    }

    public int getWinningMargin() {
        return winningMargin;
    }
    

    // ---------- NEW: Compute Winner & Margin ----------
    private void computeWinner() {
        String winner = null;
        int maxVotes = -1;
        int secondMax = -1;

        for (Map.Entry<String, Integer> entry : totalVotes.entrySet()) {
            int votes = entry.getValue();
            String party = entry.getKey();

            if (votes > maxVotes) {
                secondMax = maxVotes;
                maxVotes = votes;
                winner = party;
            } else if (votes > secondMax) {
                secondMax = votes;
            }
        }

        this.winnerParty = winner;
        this.winningMargin = maxVotes - secondMax;
    }
    
    // ---------- Display ----------
    public void display() {
        System.out.println("------ Constituency Summary ------");
        System.out.println("Constituency: " + constituency);

        for (Map.Entry<String, Integer> entry : totalVotes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Total Votes: " + totalVoteCount);
        System.out.println("Total Registered Voters: " + totalRegistered);

        System.out.println("Winner: " + winnerParty);
        System.out.println("Winning Margin: " + winningMargin);

        System.out.println("----------------------------------");
    }
}
