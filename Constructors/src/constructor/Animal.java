package constructor;
// first create a parent class because relation between parent class and child class
public class Animal {
	String Food;
	String Name;
	double price;
// Animal also has its own main. But we will NOT run this. We will run Dog's main. If you run Animal, it will only print these 2 lines.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a=new Animal();
	}
		
	void Animal() {
		
		System.out.println("parent class is calling ");
System.out.println("paretn class is calling child class");
	}

}
//extends Animal = Dog gets Animal's property.
//Child or Sub or Derived 
  class Dog extends Animal{
	 String Food="pedigree";//  Child's own Food
	  String Name="German sheperd";
	  double price=10000.0;
 
  public static void main(String[] args) {
      System.out.println("Dog class main method staretd ");
      Dog d=new Dog();
      d.Animal();
      System.out.println(" Dog Food:"+d.Food);
      System.out.println("Dog Name:"+d.Name);
      System.out.println("Dog price:"+d.price);
  }
}