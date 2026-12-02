package Workshop;

public class question11 {
	public static void main(String[] args) {
		Book book = new Book();
		book.title = "The Stranger";
		book.author = "Albert Camus";
		book.year = 1942;
		
		System.out.println(book);
	}
}

class Book{
	String title;
	String author;
	int year;
	
	@Override
	public String toString() {
		return "Title " + title + 
				", Author " + author + 
				", Year " + year;
	}
}