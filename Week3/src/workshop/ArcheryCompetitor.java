package workshop;

public class ArcheryCompetitor extends Competitor{

	public ArcheryCompetitor(int competitorID, String name) {
		super(competitorID, name);
	}
	
	@Override
	public double getOverallScore() {
		return 95.5;
	}
	
	public void displayBowType() {
		System.out.println("type bow");
	}
}
