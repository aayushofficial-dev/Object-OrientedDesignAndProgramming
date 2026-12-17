package workshop;

public class BeginnerCompetitor extends XXXCompetitor {
	
	
	public BeginnerCompetitor(String firstName, String lastName, double s1, double s2, double s3, 
			String country, String level) {
		
		super(firstName, lastName, s1, s2, s3, "Beginner", country);
	}

	@Override
	public double getOverallScore() {
		return (score1 +  score2 + score3) / 3;
	}
}
