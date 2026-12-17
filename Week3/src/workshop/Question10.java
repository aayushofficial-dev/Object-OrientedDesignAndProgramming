package workshop;

import java.util.ArrayList;

public class Question10 {
	public static void main(String[] args) {
		Competitor c1 = new ArcheryCompetitor(1, "Pankaj Shah");
		Competitor c2 = new EsportsCompetitor(2, "Aayush Shah");
		Competitor c3 = new ShootingCompetitor(3, "Ram");
		
		ArrayList<Competitor> competitors = new ArrayList<>();
		
		// adding objects
		competitors.add(c1);
		competitors.add(c2);
		competitors.add(c3);
		
		 for (Competitor c : competitors) {
			 System.out.println(c.getFullDetails());
		 }
	}
}
