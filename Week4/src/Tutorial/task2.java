package Tutorial;

public class task2 {
	public static void main(String[] args) {
		try {
			int a = 22;
			int b = 0;
			
			int result = a / b;		
			
			System.out.println(result);
		} catch (Exception e) {
			System.out.println(e.getClass().getName());
		}
	} 
}
