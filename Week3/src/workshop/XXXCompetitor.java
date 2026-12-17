package workshop;

public class XXXCompetitor {
	
	private int competitorID;
	private Name name;
	private String level;
	private String country;
	
	protected double score1;
	protected double score2;
	protected double score3;
	
	
	public XXXCompetitor(String firstName, String lastName, double score1, double score2, double score3,  		String level, String country) {
		
		name = new Name(firstName, lastName);
		
		this.level = level;
		this.country = country;
		
		this.score1 = score1;
		this.score2 = score2;
		this.score3 = score3;
	}
	
	public void setCompetitorID(int id) {
		competitorID = id;
	}
	
	public void setLevel(String level) {
		if (level.equals("Beginner") ||
			level.equals("Intermediate") ||
			level.equals("Advanced")) {
			
			this.level = level;
		} else {
			System.out.println("Invalid level!");
		}
	}
	
	public void setCountry(String c) {
		country = c;
	}
	
	public int getCompetitorID() {
		return competitorID;
	}
	
	public String getName() {
		return name.getFirstName() + name.getLastName();
	}
	
	public String getLevel() {
		return level;
	}
	
	public String getCountry() {
		return country;
	}
	
	// method 1: simple average
	public double getOverallScore() {
		return score1 + score2 + score3 / 3;
	}
	
	// method 2: weighted average
	public double getOverallScore(double score1, double score2, double score3) {
		double w1 = 1;
		double w2 = 2;
		double w3 = 3;
		
		if (level.equals("Beginner")) {
			w1 = 1;
			w2 = 2;
			w3 = 3;
		} else if (level.equals("Intermediate")) {
			w1 = 2;
			w2 = 3;
			w3 = 4;
		} else if (level.equals("Advanced")) {
			w1 = 3;
			w2 = 4;
			w3 = 5;
		}
		
		return (score1 * w1 + score2 * w2 + score3 * w3) / (w1 + w2 + w3);
	}
	
}
