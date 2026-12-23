package Workshop;

public class task4 {
	public static void main(String[] args) {
		try {
			// ArithmeticException
			int a = 10;
			int b = 0;

			System.out.println("Result: " + a / b);

			// ArrayIndexOutOfBoundsException
			int[] num = { 1, 2, 3 };
			System.out.println(num[5]);
			
			// NullPointerException
			String name = null;
			System.out.println(name.length());
			
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
		}
	}
}
