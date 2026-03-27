package Bookstoresystem;

import java.util.Scanner;

public class Book {
	String title;
	int quantity;
	double price;
	String isbn;
	String author;
	static  String[] arrisbn=new String [100];
	static	int countisbn=0;
	public Book() {
		this.title=null;
		this.author=null;
		this.isbn=null;
		this.price=0;
		this.quantity=0;
		}
	public Book(String title, String author, String isbn, double price, int quantity) {
		this.price=price;
		this.quantity=quantity;
		this.title=title;
		this.author=author;
		for(int i=0;i<countisbn;i++) {
			if (arrisbn[i].equals(isbn)) {
System.out.println("The Isbn already exists pls try again (unique value) \n");
				Scanner scan1= new Scanner(System.in);
				isbn= scan1.next();
}
			}

		if (countisbn>=arrisbn.length) {
			String arr2[]=new String [2*arrisbn.length];
			System.arraycopy(arrisbn, 0, arr2, 0,arrisbn.length);
			arrisbn=arr2;
		}
		
			arrisbn[countisbn++] = isbn;
	 this.isbn=isbn;
		
		}
	
		
		
	
	public void updateQuantity(int delta) {
		if(delta<0) { 
		this.quantity+=delta;}
	//	else if(delta<0) {
			this.quantity-=delta;}
//	}
	public String getTitle() {
		//System.out.println(this.title);
		return this.title;
	}
	public int getQuantity() {
		//System.out.println(this.quantity);
		return this.quantity;
		
	}
	public double getPrice() {
		//System.out.println(this.price);
		return this.price;
	
	}
	public String getAuthor() {
		//System.out.println(this.author);
		return this.author;
		
	}
	public String getIsbn() {
		//System.out.println(this.isbn);
		return this.isbn;
	
	}
	@Override
	public String toString() {
	
		return "(title:" +title+"  ,author:"+author+" ,isbn:"+isbn +" ,price="+price+
				" ,quantity="+quantity +")";
	}

}
