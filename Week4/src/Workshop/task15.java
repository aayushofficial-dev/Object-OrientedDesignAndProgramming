package Workshop;

public class task15 {
	public static void method1() throws ArithmeticException {
		int result = 10 / 0;
		System.out.println(result);
	}
	
	public static void method2() throws ArithmeticException {
		method1();
	}
	
	public static void main(String[] args) {
		try {
			method2();
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
}
