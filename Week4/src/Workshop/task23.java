package Workshop;

public class task23 {
	public static void registerStudent(String name, int age, int marks) throws InvalidNameException, InvalidAgeException, InvalidMarksException {
		if (name == null || name.trim().isEmpty()) {
			throw new InvalidNameException("Student name cannot be empty or numeric.");
		}
		
		if (age < 18) {
			throw new InvalidAgeException("Age must be 18 or above.");
		} 
		
		if (marks < 0 || marks > 100) {
			throw new InvalidMarksException("Marks must be between 0 and 100.");
		}
		
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Marks: " + marks);
	}
	public static void main(String[] args) {
		try {
			registerStudent("Aayush Shah", 20, 76);
		} catch (InvalidNameException e) {
			System.out.println(e.getMessage());
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		} catch (InvalidMarksException e) {
			System.out.println(e.getMessage());
		}
	}
}
