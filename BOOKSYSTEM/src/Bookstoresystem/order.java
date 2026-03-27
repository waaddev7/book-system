package Bookstoresystem;

import java.util.*;
//import java.util.List&Date;

public class order {
	double totalPrice;
	String shippingStatus;
	int orderid;
	List<Book> items;
	//=new ArrayList<Book>();
	Date date;
	static int orderCount=0;
	public order(List<Book> items1) {
		for(Book b:items1) {
				this.items=items1;
				orderid=++orderCount;
				date=new Date();
				shippingStatus="Pending ";
				// totalPrice+=b.getPrice();
		
		}
		
	}	
	

	@SuppressWarnings("unused")
	private void calculateTotalPrice() {
		totalPrice=0;
		for (Book b:items){
			this.totalPrice+=b.getPrice();
			
			}
		
	}
	public void updateShippingStatus(String status) {
		if (status =="Pending"||status =="Shipped")
		shippingStatus=status;
		else 
			System.out.println("Invalid input");
	}

	@Override
	public String toString() {
	
		return  "\n{items: "+ items+"\n orderid="+ orderid +" , date:"+ date+ ", totalPrice="+totalPrice
				+", shippingStatus="+shippingStatus +"}";
	}
	
}
