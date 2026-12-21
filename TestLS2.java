//2. Store a hardcoded string "Java123". 
//Take a string input and print "Access Granted" if both strings match.

package programs;

import java.util.Scanner;

public class TestLS2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String hardcode="Java123";
Scanner sc=new Scanner(System.in);
System.out.println("Enter string");
String givenstring=sc.next();
if(hardcode.equalsIgnoreCase(givenstring)) {
	System.out.println("Access Granted");
}else {
	System.out.println("doesn't match");
}
	}

}
