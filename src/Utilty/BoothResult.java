package Utilty;

public class BoothResult {
	    private String boothName;
	    private String constituency;
	    private String party;
	    private int votes;
	    private int registered;

	    public BoothResult(String boothName, String constituency, String party, int votes, int registered) {
	        this.boothName = boothName;
	        this.constituency = constituency;
	        this.party = party;
	        this.votes = votes;
	        this.registered = registered;
	    }

	    public String getBoothName() { return boothName; }
	    public String getConstituency() { return constituency; }
	    public String getParty() { return party; }
	    public int getVotes() { return votes; }
	    public int getRegistered() { return registered; }
}
