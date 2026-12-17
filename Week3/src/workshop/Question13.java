package workshop;

public class Question13 {
	public static void main(String[] args) {
		Competitor c = new EsportsCompetitor(1, "Aayush Shah");
		
		if (c instanceof EsportsCompetitor) {
			EsportsCompetitor ec = (EsportsCompetitor) c;
			
			System.out.println("Game played: " + ec.getGamePlayed());
		}
	}
}
