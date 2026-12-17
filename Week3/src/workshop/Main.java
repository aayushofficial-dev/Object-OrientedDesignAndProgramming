package workshop;

public class Main {
	public static void main(String[] args) {
		// question 1, 2, 3
		Name n1 = new Name("Aayush", "Shah");
		
		AdvancedCompetitor a1 = new AdvancedCompetitor("Aayush", "Shah", 90, 80, 70, "Beginner", "Nepal");
		
		a1.setCompetitorID(1);
		a1.setLevel("Advanced");
		a1.setCountry("Nepal");
		
		System.out.println("ID: " + a1.getCompetitorID());
		System.out.println("Name: " + a1.getName());
		System.out.println("Level: " + a1.getLevel());
		System.out.println("Country: " + a1.getCountry());
		
		// 3. Immutable Name
		System.out.println("FirstName: " + n1.getFirstName());
		System.out.println("LastName: " + n1.getLastName());
		
		// updating fields
		a1.setCompetitorID(101);
		a1.setCountry("India");
		
		// after updating
		System.out.println(a1.getCompetitorID());
		System.out.println(a1.getCountry());
		
		// 4. Runtime polymorphism
		XXXCompetitor competitor = new AdvancedCompetitor("Aayush", "Shah", 90, 85, 65, "Beginner", "Nepal");
		
		System.out.println("OverallScore: " + competitor.getOverallScore());
		
		// 5. Method Overloading
		System.out.println("Simple Average: " + competitor.getOverallScore());
		System.out.println("Weighted Average: " + competitor.getOverallScore(80, 90, 85));
		
		// 8. Upcasting:
		XXXCompetitor c = new AdvancedCompetitor("Aayush", "Shah", 20, 30, 40, "Intermediate", "UK"); 
		
		System.out.println(c.getOverallScore());
		
		// Explain why c can only access methods in XXXCompetitor (parent class).
		// ==> because c belongs to the parent reference. 
		
		// downcasting
		((AdvancedCompetitor) c).extraTraining();
		
		
	}
}
