package tutorial;

class Competitor {
	public double getOverallScore() {
		return 0;
	}
}

class Shooter extends Competitor {
	@Override
	public double getOverallScore() {
		return 9.9;
	}
}


public class Task3 {
	public static void main(String[] args) {
		Competitor c = new Shooter();
		
		System.out.println(c.getOverallScore());
	}
}
