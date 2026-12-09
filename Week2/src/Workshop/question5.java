package Workshop;

class Animal1 {
	Animal1() {
		System.out.println("animal created");
	}
}

class Dogs extends Animal1 {
	Dogs() {
		super();
		System.out.println("Dog created");
	}
}

public class question5 {
	public static void main(String[] args) {
		Dogs d = new Dogs();
	}
}
