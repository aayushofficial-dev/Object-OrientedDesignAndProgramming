package Tutorial;

import java.util.InputMismatchException;
import java.util.Scanner;

public class task6 {
	public static void main(String[] args) {
		try {
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Enter the first number: ");
			int a = scanner.nextInt();
			
			System.out.println("Enter the second number: ");
			int b = scanner.nextInt();
			
			int result = a / b;
			
			System.out.println("Result: " + result);
			
			scanner.close();
		} catch (InputMismatchException e) {
			System.out.println(e.getMessage());
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
}
	