package workshop;

public class IntermediateCompetitor extends XXXCompetitor {
	public IntermediateCompetitor(String firstName, String lastName, double s1, double s2, double s3, 
			String level, String country) {
		
		super(firstName, lastName, s1, s2, s3, "Intermediate", country);
	}

	@Override
	public double getOverallScore() {
		return (score1 * 2 + score2 * 2 + score3) / 5;
	}
}
