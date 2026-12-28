package Workshop;

class Calculator {
	public void divide(int a, int b) {
		try {
			int result = a / b;
			System.out.println("Result: " + result);
		} catch (ArithmeticException e) {
			System.out.println("Exception caught here in calculator class.");
			System.out.println(e.getMessage());
		}
	}
}
public class task16 {
	public static void main(String[] args) {
		Calculator c1 = new Calculator();
		
		try {
			c1.divide(10, 0);
		} catch (ArithmeticException e) {
			System.out.println("Exception rethrown and handled in main.");
			System.out.println(e.getMessage());
		}
	}
}
