package Tutorial;

class Animals {
	String name;
	int weight;
	
	Animals(String name, int weight) {
		this.name = name;
		this.weight = weight;
		
	}
	public void makeSound() {
		System.out.println("it says meow!");
	}
}

class Cats extends Animals {
	String breed;
	
	Cats(String name, int weight, String breed) {
		super(name, weight);
		this.breed = breed;
	}
	
	@Override
	public void makeSound() {
		super.makeSound();
	}
	
}
public class question5 {
	public static void main(String[] args) {
		Cats c = new Cats("kitty", 1, "Persian");
		
		System.out.println(c.name);
		System.out.println(c.weight);
		System.out.println(c.breed);
		
		c.makeSound();
	}
}
