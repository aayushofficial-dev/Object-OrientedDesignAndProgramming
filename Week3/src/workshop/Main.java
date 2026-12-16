package workshop;

public class Main {
	public static void main(String[] args) {
		XXXCompetitor competior = new XXXCompetitor("Aayush", "Shah");
		
		competior.setCompetitorID(1);
		competior.setLevel("Beginner");
		competior.setCountry("Nepal");
		
		System.out.println("Name: " + competior.getName());
		System.out.println("Competitor ID: " + competior.getCompetitorID());
		System.out.println("Level: " + competior.getLevel());
		System.out.println("Country: " + competior.getCountry());
	}
}
