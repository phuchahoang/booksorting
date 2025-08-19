package testa8;

import java.util.ArrayList;
import java.util.Collections;

public class LibraryBooks {

	public static void main(String[] args) {

		ArrayList<Book> collectionOfbooks = new ArrayList<Book>();

		// Initialize 5 books first
		Book book1 = new Book("Java Basics", "Alice Johnson", "12345", 200);
		Book book2 = new Book("Advanced Java", "Bob Smith", "67890", 400);
		Book book3 = new Book("Data Structures", "Alice Johnson", "12345", 200);
		Book book4 = new Book("Algorrithms", "Carol White", "54321", 300);
		Book book5 = new Book("Intro to Programming", "Eve Brown", "98765", 150);

		// Add 5 books to the ArrayList
		collectionOfbooks.add(book1);
		collectionOfbooks.add(book2);
		collectionOfbooks.add(book3);
		collectionOfbooks.add(book4);
		collectionOfbooks.add(book5);
		
		// Print out the initial book list
		System.out.println("---BOOK LIST---");
		for (int i = 0; i < collectionOfbooks.size(); i++) {
			System.out.println(collectionOfbooks.get(i));
		}

		// Test the equals() method
		System.out.println("---TESTING THE BOOK BASED ON PAGES---");
		// Book 1 vs 2
		if (book1.equals(book2)) {
			System.out.println("The books " + book1.getTitle() + " & " + book2.getTitle() + " have the same ISBN");
		} else {
			System.out.println("The books " + book1.getTitle() + " & " + book2.getTitle() + " have different ISBNs");
		}
		// Book 1 vs 3
		if (book1.equals(book3)) {
			System.out.println("The books " + book1.getTitle() + " & " + book3.getTitle() + " have the same ISBN");
		} else {
			System.out.println("The books " + book1.getTitle() + " & " + book3.getTitle() + " have different ISBNs");
		}

		System.out.println("\n");
		
		// Sorted books
		Collections.sort(collectionOfbooks); //As required in the question
		System.out.println("---SORTED BOOKS---");
		for (int i = 0; i < collectionOfbooks.size(); i++) {
			System.out.println(collectionOfbooks.get(i));
		}
	}
}
