package Tutorial;

class Animal {
	String name;
	double weight;
	String color;
	int age;	
}

class Dog extends Animal {
	String breed;
	boolean isIndoor;
}

class Cat extends Animal {
	double height;
}

public class question3 {
	public static void main(String[] args) {
		Dog d = new Dog();
		Cat c = new Cat();
		
		// dog
		d.name = "Buddy";
		d.weight = 16;
		d.color = "white";
		d.age = 4;
		d.breed = "labrador";
		d.isIndoor = true;
		
		System.out.println(d.name);
		System.out.println(d.weight);
		System.out.println(d.color);
		System.out.println(d.age);
		System.out.println(d.breed);
		System.out.println(d.isIndoor);
		
		// cat
		c.name = "kitty";
		c.weight = 3;
		c.color = "Grey";
		c.age = 1;
		c.height = 2;
		
		System.out.println(c.name);
		System.out.println(c.weight);
		System.out.println(c.color);
		System.out.println(c.age);
		System.out.println(c.height);
	}
}
