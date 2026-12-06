package Tutorial;

class Shape {
	String color;
	
	Shape (String color) {
		this.color = color;
	}
	public void printArea() {
		
	}
}

class Rectangle extends Shape {
	double length;
	double width;
	
	Rectangle(String color, double length, double width){
		super(color);
		this.length = length;
		this.width = width;
	}
	
	@Override
	public void printArea() {
		System.out.println(color);
		System.out.println("Area of Rectangle:" + (length * width));
	}
}

class Square extends Shape {
	int length;
	
	Square(String color, int length){
		super(color);
		this.length = length;
	}
	
	@Override
	public void printArea() {
		System.out.println(color);
		System.out.println("Area of Square: " + (length * length));
	}
}

public class question4 {
	public static void main(String[] args) {
		Rectangle r = new Rectangle("Blue", 10, 5);
		Square s = new Square("red", 5);
		
		s.printArea();
		r.printArea();
	}
}
