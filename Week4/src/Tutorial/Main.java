package Tutorial;

public class Main {
	public static void setAge(int age) throws AgeException {
		if (age < 0) {
			throw new AgeException();
		} else {
			System.out.println("Your age set Successfully " + age);
		}
		
	}
	
	public static void main(String[] args) {
		try {
			setAge(10);
		} catch (AgeException e) {
			System.out.println(e.getMessage());
		}
	}
	
}

