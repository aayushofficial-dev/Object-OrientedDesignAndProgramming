package workshop;

public class XXXCompetitor {
	
	private int competitorID;
	private Name name;
	private String level;
	private String country;
	
	public XXXCompetitor(String firstName, String lastName) {
		name = new Name(firstName, lastName);
	}
	
	public void setCompetitorID(int id) {
		competitorID = id;
	}
	
	public void setLevel(String lv) {
		if (level.equals("Beginner") ||
			level.equals("Intermediate") ||
			level.equals("Advances")) {
			
			this.level = lv;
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
}
