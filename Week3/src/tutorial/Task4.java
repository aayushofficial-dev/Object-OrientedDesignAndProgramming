package tutorial;

class Competitor1 {
	public String getName() {
		return "Unknown";
	}
	
	public int getAge() {
		return 0;
	}
	
	public String getSport() {
		return "Unknown";
	}
	
	public void showDetails() {
		System.out.println("Name: " + getName());
		System.out.println("Age: " + getAge());
		System.out.println("Sport: " + getSport());
	}
}

class Runner extends Competitor1{
	@Override
	public String getName() {
		return "Aayush";
	}
	
	@Override
	public int getAge() {
		return 20;
	}
	
	@Override
	public String getSport() {
		return "Running";
	}
}

class CompetitionManager {
	public void showDetails(Competitor1 c) {
		c.showDetails();
	}
}

public class Task4 {
	public static void main(String[] args) {
		Competitor1 c = new Runner();
		
		CompetitionManager manager = new CompetitionManager();
		
		manager.showDetails(c);
	}
}
