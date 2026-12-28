package Workshop;

public class task17 {
	public static void setAge(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Age must be 18 or above.");
		} else {
			System.out.println("You are eligible.");
		}
	}
	public static void main(String[] args) {
		// checked Exception 
		try {
			setAge(16);
		} catch (InvalidAgeException e) {
			System.out.println("Checked Exception: " + e.getMessage());
		}
		
		// Unchecked Exception 
		try {
			int a = 10;
			int b = 0;
			
			System.out.println("Result: " + a / b);
		} catch (ArithmeticException e) {
			System.out.println("Unchecked Exception: " + e.getMessage());
		}
	}
}
