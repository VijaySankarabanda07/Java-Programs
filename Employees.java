package dhruva;

public class Employees {
	int EmployeesId;
	String EmployeesName;
	 String MobileNumber;
	String DepartmentName;
	double BaseSalary;
	double Totalsalary;
	int Age;
	 String Active;
	 String Gender;
	double Bounce;
	static void shiva() {
		Employees t =new Employees ();
	
		t. EmployeesId=123;
		t. EmployeesName="vijay";
		t. MobileNumber ="987654321";
		t. DepartmentName=" cashier";
		t. BaseSalary= 9999.0;
		t. Totalsalary=10000.0;
		t. Age=24;
		t.Active="true";
		t.Gender="male";
		t.Bounce =1500;
		t.display();
		Employees t1 =new Employees ();
	
		t1. EmployeesId=124;
		t1. EmployeesName="jay";
		t1. MobileNumber ="9987654321";
		t1. DepartmentName=" single window";
		t1. BaseSalary= 9999.0;
		t1. Totalsalary=10000.0;
		t1. Age=24;
		t1.Active="true";
		t1.Gender="male";
		t1.Bounce =1500;
		t1.display();
		Employees t2 =new Employees ();
		
		t2. EmployeesId=124;
		t2. EmployeesName="jaya";
		t2. MobileNumber ="99876543432";
		t2. DepartmentName=" manager";
		t2. BaseSalary= 18000.0;
		t2.Totalsalary=20000.0;
		t2. Age=26;
		t2.Active="false";
		t2.Gender="male";
		t2.Bounce =1500;
		t2.display();
		

		
	}
	void display(){
		System.out.println(EmployeesId);
		System.out.println(EmployeesName);
		System.out.println(MobileNumber);
		System.out.println(DepartmentName);
		System.out.println(BaseSalary);
		System.out.println(Totalsalary);
		System.out.println(Age);
		System.out.println(Active);
		System.out.println(Gender);
		System.out.println(Bounce);
		System.out.println(add());
	}
	double add(){
		return (BaseSalary+Bounce);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		shiva();

	}

}
