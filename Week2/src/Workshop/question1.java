package Workshop;

class Vehicle {
	void start() {
		System.out.println("Car starting!");
	}
}

class Car extends Vehicle {
	@Override  
	void start() {
		super.start();
		System.out.println("Car started!");
	}
}

public class question1 {
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
	}
}