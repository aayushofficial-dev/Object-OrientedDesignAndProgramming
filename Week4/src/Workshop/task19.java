package Workshop;

import java.util.InputMismatchException;
import java.util.Scanner;

public class task19 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		try {
			System.out.println("Enter your age: ");
			int age = scanner.nextInt();
			
			System.out.println("Your age is: " + age);
		} catch (InputMismatchException e) {
			System.out.println(e.getMessage());
		} finally {
			scanner.close();
		}
	}
}
