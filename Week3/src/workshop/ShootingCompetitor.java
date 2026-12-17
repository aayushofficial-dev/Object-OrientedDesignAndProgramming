package workshop;

public class ShootingCompetitor extends Competitor{

	public ShootingCompetitor(int competitorID, String name) {
		super(competitorID, name);
		
	}
	
	@Override
	public double getOverallScore() {
		return 75.5;
	}
	

    public void displayShootingType() {
        System.out.println("Shooting Type: Rifle");
    }
}
