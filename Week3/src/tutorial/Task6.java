package tutorial;

class Competitor3{
	public void showDetails() {
		System.out.println("I am class competitor3");
	}
}

class Runner1 extends Competitor3 {
	public void displayRunningDetails() {
		System.out.println("I am running..");
	}
}

public class Task6 {
	public static void main(String[] args) {
		Competitor3 c = new Competitor3();
		
		try {
			// downcasting
			Runner1 r = (Runner1) c;
			
			r.displayRunningDetails();
			
		} catch (Exception e) {
			System.out.println("Invalid downcasting!");
		}
 	}
}
