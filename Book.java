package testa8;

public class Book implements Comparable <Book> {
	public String title;
	public String author;
	public String isbn;
	public int pages;
	
	//Default constructor
	public Book () {
		title = "No title found";
		author = "No author found";
		isbn = "No isbn found";
		pages = 0;
	}
	//Constructors take coming parameters
	public Book (String title_, String author_, String isbn_, int pages_) {
		title = title_;
		author = author_;
		isbn = isbn_;
		pages = pages_;
	}
	//Getters
	public String getTitle() {
		return title;
	}
	public String getAuthor () {
		return author;
	}
	public String getisbn() {
		return isbn;
	}
	public int getPages() {
		return pages;
	}
	
	@Override
	public boolean equals(Object o) {
		if (o instanceof Book) {
			Book other = (Book) o;
			return isbn == other.isbn;
		}
		return false;
	}
	
	@Override
	//CompareTo
	public int compareTo (Book other) {
		if (pages != other.pages) {
			return pages - other.pages;
		}
		else {
			return (title.compareTo(other.title));
		}
	}
	
	@Override
	public String toString () {
		return ("Title:\t " + title + "\n" + "Author:\t " + author + "\n" + "ISBN:\t " + isbn + "\n" + "Pages:\t " + pages + "\n");
	}
}
