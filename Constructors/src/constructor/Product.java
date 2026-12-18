

// Create a Product class with productName and price. Inside the parameterized constructor and print the data by using display() method


package constructor;

public class Product { 
	String productName;
	double price;
	Product(String productName,double price){
		this.productName=productName;
		this.price= price;
	}
	
	public Product(Product p2) {
		this.productName= p2.productName;
		this.price=p2.price;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Product p=new Product("mobile",10000.0);
Product p2=new Product(p);
System.out.println(" productname is mobile");
System.out.println("***************************");
p.display();
p2.display();

	}
void display() {
	System.out.println("productname="+productName);
	System.out.println("productprice="+price);
}
}
