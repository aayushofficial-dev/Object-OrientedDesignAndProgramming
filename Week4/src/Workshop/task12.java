package Workshop;

public class task12 {
	static int sample() {
		try {
			System.out.println("Returning a number 10: ");
			return 10;
		} catch (Exception e) {
			System.out.println("Returning a number 20 inside catch: ");
			return 20;
		} finally {
			 System.out.println("this block always executed.");
		}
	}
	public static void main(String[] args) {
		int result = sample();
		System.out.println(result);
	}
}
