package Workshop;

public class task14 {
	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			
			System.out.println("Result: " + a / b);
			
			int[] c = {1, 2, 3};
			System.out.println(c[4]);
			
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
