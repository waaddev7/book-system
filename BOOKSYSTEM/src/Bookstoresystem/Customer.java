package Bookstoresystem;
import java.util.*;
public class Customer {
List <order>orders;
String name;
String email;
String address;
public Customer(String name, String email, String address) {
this.name=name;
this.email=email;
this.address=address;
orders=new ArrayList<order>();
} 
public Customer() {
	// TODO Auto-generated constructor stub
}
public void placeOrder(order order1){
		orders.add(order1);
		System.out.println(order1);
	
}
public List<order> getOrderHistory(){
int i=1;
for (order o:orders) {
	System.out.println("order "+i+"=  "+   o);
	i++;
}
	return  orders;
	
}	

}
