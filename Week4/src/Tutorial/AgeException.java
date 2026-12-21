package Tutorial;

public class AgeException extends Exception{
	public AgeException() {
		super("Age cannot be less than 0.");
	}
}
