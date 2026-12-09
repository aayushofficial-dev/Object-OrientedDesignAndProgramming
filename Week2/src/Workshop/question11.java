package Workshop;

interface Readable {
	void read();
}

interface Writable {
	void write();
}

class Book implements Readable, Writable {

	@Override
	public void write() {
		System.out.println("Write");
		
	}

	@Override
	public void read() {
		System.out.println("Read");
	}
}

public class question11 {
	public static void main(String[] args) {
		Book b = new Book();
		
		b.write();
		b.read();
	}
}
