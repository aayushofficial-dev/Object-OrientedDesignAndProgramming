package Workshop;

abstract class Shape{
	abstract void area();
}

class Circle extends Shape{
	double radius = 5.5;
	
	public void area() {
		double area = Math.PI * radius * radius;
		System.out.println("Area of circle: " + area);
	}
}

class Rectangle extends Shape {
	double length = 10;
	double width = 5;
	
	public void area() {
		double area = length * width;
		System.out.println("Area of Rectangle: " + area);
	}
}

public class question7 {
	public static void main(String[] args) {
		Circle c = new Circle();
		c.area();
		
		Rectangle r = new Rectangle();
		r.area();
	}
}
