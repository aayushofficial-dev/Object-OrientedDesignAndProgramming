package tutorial;

class Competitor2 {
	public void showDetails() {
		System.out.println("I am class Competitor2");
	}
}

class Shooter1 extends Competitor2 {
	public void displayGunType() {
		System.out.println("Gun Type: Rifle");
	}
}

public class Task5 {
	public static void main(String[] args) {
		
		// upcasting
		Competitor2 c = new Shooter1();
		
		if (c instanceof Shooter1) {
			// downcasting
			Shooter1 s = (Shooter1) c;
			
			s.displayGunType();
		} else {
			System.out.println("Object is not shooter");
		}
	}
}
