package Tutorial;
import java.util.Scanner;

//Write a Java program to calculate the sum of two numbers the user enters and display the result.

public class question6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number:");
		int a = sc.nextInt();
		
		System.out.print("Enter second number:");
		int b = sc.nextInt();
		
		System.out.printf("Sum of " + a + " and " + b + " is:" + (a + b));
	}
}
