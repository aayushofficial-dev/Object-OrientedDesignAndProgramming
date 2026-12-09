package Workshop;

class Vehicle1 {
	void start() {
		System.out.println("Parent class");
	}
}

class Car1 extends Vehicle1 {
	@Override 
	public void start() {
		super.start();
		System.out.println("Child class");
	}
}

public class question6 {
	public static void main(String[] args) {
		Car1  c = new Car1();
		c.start();
	}
}
