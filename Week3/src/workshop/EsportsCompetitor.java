package workshop;

public class EsportsCompetitor extends Competitor{

	public EsportsCompetitor(int competitorID, String name) {
		super(competitorID, name);
	}
	
	@Override
	public double getOverallScore() {
		return 90.0;
	}
	
	public String getGamePlayed() {
		return "Pes";
	}
}
