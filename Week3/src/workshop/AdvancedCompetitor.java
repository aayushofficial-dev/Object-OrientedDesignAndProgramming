package workshop;

public class AdvancedCompetitor extends XXXCompetitor{

	public AdvancedCompetitor(String firstName, String lastName, double s1, double s2, double s3,
		String level, String country) {
		
		super(firstName, lastName, s1, s2, s3, level, country);
	}
	
	@Override
	public double getOverallScore() {
		return (score1 * 3 + score2 * 4 + score3 * 5) / 12;
	}

}
