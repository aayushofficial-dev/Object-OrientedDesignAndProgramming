package Workshop;

class chaining {
	public void data() throws Exception{
		try {
			int result = 7 / 0;
		} catch (ArithmeticException e) {
			throw new Exception("Unable to show value: ", e);
		}
	}
}
public class task20 {
	public static void main(String[] args) {
		chaining c = new chaining();
		
		try {
			c.data();
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
			System.out.println("Original Cause: " + e.getCause());
		}
	}
}
