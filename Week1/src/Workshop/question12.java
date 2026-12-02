package Workshop;

public class question12 {
	public static void main(String[] args) {
		Rectangle r1 = new Rectangle(10, 5);
		System.out.print(r1);
	}
}

class Rectangle {
	double width;
	double height;
	
	Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}
	
	@Override
	public String toString() {
		return "Width: " + width + ", Height: " + height;
	}
}