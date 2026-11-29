package Tutorial;

//How do you override the toString() method and why is it considered a good practice to override it?

public class question7 {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.name = "Aayush";
		s1.age = 19;
		System.out.println(s1);
	}
}

class Student {
	String name;
	int age;
	
	@Override
	public String toString() {
		return "Name: " + name + " Age: " + age;
	}
}