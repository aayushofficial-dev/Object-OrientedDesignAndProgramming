package Workshop;

interface Swimable {
	void swim();
}

interface Flyable1 {
	void fly();
}

class Duck implements Swimable, Flyable1 {
	@Override
	public void fly() {
		System.out.println("Duck can fly.");
	}

	@Override
	public void swim() {
		System.out.println("Duck can swim.");
	}
	
}
public class question10 {
	public static void main(String[] args) {
		Duck d = new Duck();
		
		d.fly();
		d.swim();
	}
}
