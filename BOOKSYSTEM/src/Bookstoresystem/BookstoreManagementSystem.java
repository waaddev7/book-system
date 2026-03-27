package Bookstoresystem;
import java.util.*;

import javax.swing.JOptionPane;
public class BookstoreManagementSystem {
 static Inventory inv=new Inventory();

static void  searchBook() {	
	
		  System.out.print("Enter query  to search: ");
		Scanner scan2= new Scanner(System.in);
		String ti1=scan2.next();
	inv.searchBooks(ti1);	
		 }
static  List <Book>listbook1=new ArrayList<Book>();
static  List <Customer>lis=new ArrayList<Customer>();
static  Map <String,order>mapor=new HashMap<String,order>();
 public static void main (String[]args ) {
 
	  
	boolean i=true;
	while(i) {
		
		System.out.println("**********   THE MENU   **********");
		System.out.println("	1. Add book");
		System.out.println("	2. Search about book");
		System.out.println("	3. Find a book");
		System.out.println("	4. Create a customer and place an order ");
		System.out.println("	5. Update shipping status");
		System.out.println("	6. View customer order history");
		System.out.println("	7.exite");
		System.out.println("Choose the number you want from the menu:	");
		Scanner scan= new Scanner(System.in);
		int in =scan.nextInt();		
	 switch(in) {
	 
	 case 1:{ 
		
		 System.out.println("Enter Book information");
		Scanner scan1= new Scanner(System.in);
		System.out.print("Enter title: ");
		String ti= scan1.next();
		 System.out.print("Enter author: ");
		String au= scan1.next();
		  System.out.print("Enter isbn: ");
		String is= scan1.next();
		 System.out.print("Enter price: ");
		double pr= scan1.nextDouble();
		System.out.print("Enter quantity: ");
		int qu=scan.nextInt();
		Book mybook1= new Book(ti,au,is,pr,qu);
		inv.addBook(mybook1);
		System.out.println("The book has been added to the inventory "+inv.books);
		
		 break;
	}
	 case 2:
	 { 
		 searchBook();
		 break;
	}
	 case 3:
	 {  System.out.print("Enter isbn  to find: ");
		String isbn=scan.next();
	inv.findBook(isbn);
		 break; 
	 }
	 
	 case 4:
	 { 
		 System.out.println("Enter Customer information");
	
		System.out.print("Enter name : ");
		String na=scan.next();
		System.out.print("Enter email : ");
		 String em=scan.next();
		 System.out.print("Enter address : ");
		 String ad=scan.next();
		 Customer cu=new Customer(na,em,ad); 
		Boolean b=true;
		order ord=new order( listbook1);
		mapor.put(cu.email,ord);
		
    while(b) { 
    	System.out.print("Enter isbn you want to order : ");
         String is=scan.next();       
        Book book=inv.findBook(is);    
		 
		if (book != null) {
            listbook1.add(book);
            System.out.println("Book added to listorderbook.");
        } else {
            System.out.println("Book not found.");
        }
        System.out.print("Do you want to add another book to the order? (y or n): ");
        String yn = scan.next();
        if (yn.equals("n")) {
           b = false;
        }
      
      }
    lis.add(cu);
	  cu.placeOrder(ord);
	 break; 
		 }
	 case 5:{
			/*System.out.print("Enter email cust you want to update : ");
		 String st=scan.next();
		 for(Customer s:lis) {
			  if (s.email.equals(st)) 
				for(order r:mapor.values()){		
		 r.updateShippingStatus(st);}
		 }
		 ) {}*/
		 @SuppressWarnings("resource")

		 String name= new Scanner(System.in).nextLine();

		 System.out.println("Enter the order id:");

		 @SuppressWarnings ("resource")

		 int id= new Scanner(System.in).nextInt();
		 s.nextLine();
	 Customer targetCustomer= null;//find wish customer from the list of customers for (Customerc: customers) {

		 if (cu.name.equals(name)) {
		 targetCustomer = c;
	 break;

		 }


		 } if (targetCustomer = null)

		 System.out.println("Customer not found.");

		 else {//customer is founded

		 order targetOrder = null;// find the order that want to be updated in the customer for (Order o: targetCustomer.orders) {

		 if (o.orderld = id) {

		 targetOrder= o;

		 break;

		 }
		 if (targetOrder == null)

		 System.out.println("Order not found for this customer");
		
	 }
	 case 6:{
		 System.out.print("Enter email cust you want to history : ");
	 String st=scan.next();
	 
		
	 }
	 }
	}
 }  
   	/*	
   	System.out.println(mybook.getIsbn());

	  	System.out.println(mybook1.getIsbn());
	
	// mybook.updateQuantity(-1);
	// mybook.updateQuantity(-4);

	// 
	 Inventory inv=new Inventory ();
	 inv.addBook(mybook1);
    
    
	//System.out.println(inv.books);//}
	;
	
	// mybook("java","haya","wa123177-",50,3);//????
	//System.out.println(mybook);
	
	 System.out.println(mybook);
	 mybook.getTitle();
	 
	mybook.getAuthor());
	 System.out.println( mybook.getIsbn()); 
	 mybook.getPrice());
	
	 List <Book> ordertest=new ArrayList<Book>();
	 List <Book> ordertestt=new ArrayList<Book>();
	 ordertest.add(mybook);
	 ordertestt.add(mybook1);
	 order or1=new order(ordertest);
	 order or2=new order(ordertestt);
	
	//or1);
	Customer cu=new Customer("ali","waad@gmail","ruj");
       cu.placeOrder(or1);
        cu.placeOrder(or2);
        System.out.println(cu.getOrderHistory());*/
       }
 

