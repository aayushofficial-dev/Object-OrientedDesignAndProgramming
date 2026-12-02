package Workshop;

import java.util.Scanner;

public class question5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the length of one side:");
		double length = sc.nextDouble();
		
		double areaOfSquare = length * length;
		
		System.out.println("Area of a Square: " + areaOfSquare);
		
		sc.close();
	}
}
