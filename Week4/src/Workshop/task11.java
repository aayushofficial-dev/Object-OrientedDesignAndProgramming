package Workshop;

public class task11 {
	public static void main(String[] args) {
		
		try {
			String[]  names = {
					"Pankaj Shah",
					"Aayush Shah",
			};
			
			System.out.println(names[3]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("This block run either if the output is false.");
		}
	}
}
