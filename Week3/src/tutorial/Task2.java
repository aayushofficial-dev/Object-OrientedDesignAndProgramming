package tutorial;

class AreaCalculator {
	public void calculateArea(int length, int width) {
		double areaOfRectangle = length * width;
		System.out.println("Area of rectangle: " + areaOfRectangle);
	}
	
	public void calculateArea(double side) {
		double areaOfCircle = side * side;
		System.out.println("Area of a circle: " + areaOfCircle);
	}
	
	public void calculateArea(double base, double height) {
		double areaOfTriangle = 0.5 * base * height;
		System.out.println("Area of Triangle: " + areaOfTriangle);
	}
}


public class Task2 {
	public static void main(String[] args) {
		AreaCalculator area = new AreaCalculator();
		
		area.calculateArea(10, 5);
		area.calculateArea(5);
		area.calculateArea(5.0, 5.0);
	}
}
