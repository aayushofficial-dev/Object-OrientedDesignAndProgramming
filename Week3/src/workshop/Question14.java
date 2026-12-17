package workshop;

public class Question14 {
	public static void main(String[] args) {
		Competitor c = new ArcheryCompetitor(1, "Pankaj Shah");
		
		try {
			EsportsCompetitor ec = (EsportsCompetitor) c;
			
			System.out.println(ec.getGamePlayed());
		} catch (ClassCastException e) {
			System.out.println("ClassCastException occurred!");
			System.out.println("Cannot convert ArcheryCompetitor into EsportsCompetitor.");
		}
	}
}
