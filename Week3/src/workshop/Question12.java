package workshop;

import java.util.ArrayList;

public class Question12 {
	public static void main(String[] args) {
		ArrayList<Competitor> competitors = new ArrayList<>();
		
		competitors.add(new ArcheryCompetitor(1, "Pankaj Shah"));
		competitors.add(new EsportsCompetitor(2, "Aayush Shah"));
		competitors.add(new ShootingCompetitor(3, "Ram"));
		
		for (Competitor c : competitors) {
			
			if (c instanceof ArcheryCompetitor) {
				ArcheryCompetitor ac = (ArcheryCompetitor) c;
			} else if (c instanceof EsportsCompetitor) {
//				EsportsCompetitor ec = (EsportsCompetitor) c;
				
				System.out.println(
						((EsportsCompetitor) c).getGamePlayed());
				
			} else if (c instanceof ShootingCompetitor) {
				ShootingCompetitor sc = (ShootingCompetitor) c;
			}
		}
	}
}

