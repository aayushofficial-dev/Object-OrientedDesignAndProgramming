package Workshop;

interface Flyable {
	void Fly();
}

class Bird implements Flyable{
	public void Fly() {
		System.out.println("Bird is Flying");
	}
}

class Animals {
	void eat() {
		System.out.println("Animal class");
	}
}

class Eagle extends Animals implements Flyable{
	public void eat() {
		super.eat();
	}
	public void Fly() {
		System.out.println("Eagle is Flying");
	}
}

public class question4 {
	public static void main(String[] args) {
		Eagle e = new Eagle();
		
		e.eat();
		e.Fly();
	}
}
