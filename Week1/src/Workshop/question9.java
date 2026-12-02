package Workshop;

import java.util.Scanner;

public class question9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the radius: ");
		double radius = sc.nextDouble();
		
		double areaOfCircle = Math.PI * radius * radius;
		
		System.out.println("Area of a Circle: " + areaOfCircle);
		
		sc.close();
	}
}
