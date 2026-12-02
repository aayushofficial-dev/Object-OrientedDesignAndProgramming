package Workshop;

public class question4 {
	public static void main(String[] args) {
		int a = 5;
		int b = 6;
		int c = 4;
		
		double s = (a + b + c) / 2;
		
		double areaOfTriangle = Math.sqrt(s * (s - a) * (s - b) * (s - c));
		
		System.out.println("Area of a triangle: " + areaOfTriangle);
	}
}
