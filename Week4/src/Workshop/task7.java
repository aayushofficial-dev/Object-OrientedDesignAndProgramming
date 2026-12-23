package Workshop;

public class task7 {
	public static void main(String[] args) {
		
		try {
			int a = 7;
			int b = 0;
			System.out.println("Result: " + a / b);
			
			int[] c = {1, 2, 3, 4, 5};
			System.out.println(c[10]);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
			
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
