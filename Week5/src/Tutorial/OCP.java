package Tutorial;

interface Shape {
	double calculateArea();
}

class Circle implements Shape {
	public double calculateArea() {
		return 3.14 * 5 * 5;
	}
}

class Rectangle implements Shape {
	public double calculateArea() {
		return 5 * 10;
	}
}

public class OCP {
	public static void main(String[] args) {
		Circle circle = new Circle();
		System.out.println(circle.calculateArea());
	}
}
