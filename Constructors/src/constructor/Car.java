
//1. Create a Car class with brand, model, and year. Create a 2-parameter constructor (brand, model) that calls a 3-parameter constructor (brand, model, 2026) using the this() keyword.



package constructor;

public class Car {
String brand;
String model;
int year;
Car(String brand,String model,int year){
	this.brand=brand;
	this.model=model;
	this.year=year;
	
}
Car(String brand,String model){
	this(brand, model,2026);
	
}
Car(String brand){
	this(brand,"luxury");
}
Car(){
	this("RollsRoyal" );
	
	System.out.println("no-arg constructor");
}
	public static void main(String[] args) {

		// TODO Auto-generated method stub\
		System.out.println("constructor chaining");
		Car c=new Car();
		c.Carinfo();

	}
void Carinfo() {
	System.out.println("*****************************");
	System.out.println(" brand of the car:"+brand);
	System.out.println(" model of the car:"+model);
	System.out.println(" year of the car:"+year);
	
	
}
}
