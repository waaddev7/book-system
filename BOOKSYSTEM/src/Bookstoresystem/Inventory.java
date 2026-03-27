package Bookstoresystem;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
Map <String , Book>books;

public Inventory(){
books=new HashMap<String ,Book>();
	}
public void addBook(Book book) {	
	books.put(book.isbn, book);
}


public Book findBook(String isbn) {
	
for( Book b:books.values()) {
	if (b.getIsbn().equals(isbn)) {
		//addBook(b);
		System.out.println("the book is:\t "+b);
		return b;
		}}
	
		JOptionPane.showMessageDialog(null,"This book is not  found in Inventory ","wellcome ",
				JOptionPane.WARNING_MESSAGE);
return null;



}

public List<Book> searchBooks(String query){
	List<Book> booklist=new ArrayList <Book>();
	for(Book b:books.values()) {
		if(b.getTitle().contains(query)) { 
			booklist.add(b);System.out.println("the book is:\t "+booklist);
	return booklist;
		}
	}	
JOptionPane.showMessageDialog(null,query +"\t Not found in inventory","wellcome ",JOptionPane.WARNING_MESSAGE);
		
	return null;
	}


}